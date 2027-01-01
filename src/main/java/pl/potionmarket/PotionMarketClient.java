package pl.potionmarket;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.item.ItemStack;
import org.lwjgl.glfw.GLFW;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PotionMarketClient implements ClientModInitializer {
    public static boolean scanning = false;
    public static int minPrice = 0;
    public static int maxPrice = 400;
    public static int minProfit = 100;
    public static int maxProfit = 1000;
    public static String status = "Gotowy";
    private static KeyBinding openMenu;
    private static KeyBinding toggleScan;
    private static final Pattern PRICE = Pattern.compile("(?i)(?:\\$| cena:?\\s*)([0-9][0-9,._]*)");

    @Override
    public void onInitializeClient() {
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.potionmarket.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G,
                "category.potionmarket"));
        toggleScan = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.potionmarket.scan", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_I,
                "category.potionmarket"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new MarketConfigScreen());
            }
            while (toggleScan.wasPressed()) {
                scanning = !scanning;
                status = scanning ? "Analiza widocznych ofert" : "Wstrzymano";
                if (client.player != null) client.player.sendMessage(
                        Text.literal("[Potion Market] " + status), true);
            }
        });

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) ->
                ScreenEvents.afterRender(screen).register((current, draw, mouseX, mouseY, tickDelta) -> {
                    if (!scanning || client.player == null || client.interactionManager == null) return;
                    if (client.player.currentScreenHandler == client.player.playerScreenHandler) return;

                    // Analizujemy wyłącznie zawartość aktualnie otwartego GUI.
                    // Nie klikamy, nie zmieniamy stron i nie potwierdzamy zakupów.
                    for (Slot slot : client.player.currentScreenHandler.slots) {
                        if (!slot.hasStack()) continue;
                        ItemStack stack = slot.getStack();
                        if (!PotionMarketLogic.isPotion(stack)) continue;

                        int price = PotionMarketLogic.readPrice(stack);
                        if (price < 0) continue;

                        boolean within = price >= minPrice && price <= maxPrice;
                        int color = within ? 0x6600FF00 : 0x66FF0000;
                        draw.fill(slot.x, slot.y, slot.x + 16, slot.y + 16, color);
                    }
                }));
    }

    public static int parsePrice(String text) {
        Matcher m = PRICE.matcher(text);
        if (!m.find()) return -1;
        try {
            return Integer.parseInt(m.group(1).replaceAll("[,._]", ""));
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }
}
