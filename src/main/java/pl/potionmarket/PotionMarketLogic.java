package pl.potionmarket;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

public final class PotionMarketLogic {
    private PotionMarketLogic() {}

    public static boolean isPotion(ItemStack stack) {
        return stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION)
                || stack.isOf(Items.LINGERING_POTION);
    }

    public static int readPrice(ItemStack stack) {
        // Ceny z AH często są zapisane w lore. Czytamy wyłącznie tekst widoczny
        // na stosie; format serwera może wymagać dopasowania po pierwszym teście.
        for (Text line : stack.getTooltip(
                net.minecraft.item.tooltip.TooltipType.BASIC)) {
            int price = PotionMarketClient.parsePrice(line.getString());
            if (price >= 0) return price;
        }
        return -1;
    }
}
