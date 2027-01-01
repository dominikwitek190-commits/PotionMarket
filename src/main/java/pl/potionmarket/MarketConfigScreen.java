package pl.potionmarket;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class MarketConfigScreen extends Screen {
    private TextFieldWidget minPrice;
    private TextFieldWidget maxPrice;
    private TextFieldWidget minProfit;
    private TextFieldWidget maxProfit;

    public MarketConfigScreen() {
        super(Text.literal("Potion Market"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        minPrice = field(cx - 100, height / 2 - 65, String.valueOf(PotionMarketClient.minPrice));
        maxPrice = field(cx - 100, height / 2 - 35, String.valueOf(PotionMarketClient.maxPrice));
        minProfit = field(cx - 100, height / 2 - 5, String.valueOf(PotionMarketClient.minProfit));
        maxProfit = field(cx - 100, height / 2 + 25, String.valueOf(PotionMarketClient.maxProfit));

        addDrawableChild(minPrice);
        addDrawableChild(maxPrice);
        addDrawableChild(minProfit);
        addDrawableChild(maxProfit);

        addDrawableChild(ButtonWidget.builder(Text.literal("Zapisz"), b -> save())
                .dimensions(cx - 100, height / 2 + 60, 95, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Zamknij"), b -> close())
                .dimensions(cx + 5, height / 2 + 60, 95, 20).build());
    }

    private TextFieldWidget field(int x, int y, String value) {
        TextFieldWidget f = new TextFieldWidget(textRenderer, x, y, 200, 20, Text.empty());
        f.setText(value);
        f.setMaxLength(10);
        return f;
    }

    private void save() {
        PotionMarketClient.minPrice = number(minPrice.getText(), 0);
        PotionMarketClient.maxPrice = number(maxPrice.getText(), 400);
        PotionMarketClient.minProfit = number(minProfit.getText(), 100);
        PotionMarketClient.maxProfit = number(maxProfit.getText(), 1000);
        close();
    }

    private int number(String value, int fallback) {
        try { return Math.max(0, Integer.parseInt(value)); }
        catch (NumberFormatException e) { return fallback; }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        int cx = width / 2;
        context.drawCenteredTextWithShadow(textRenderer, title, cx, height / 2 - 105, 0xFFFFFF);
        context.drawTextWithShadow(textRenderer, "Minimalna cena", cx - 100, height / 2 - 77, 0xAAAAAA);
        context.drawTextWithShadow(textRenderer, "Maksymalna cena", cx - 100, height / 2 - 47, 0xAAAAAA);
        context.drawTextWithShadow(textRenderer, "Minimalny zysk", cx - 100, height / 2 - 17, 0xAAAAAA);
        context.drawTextWithShadow(textRenderer, "Maksymalny zysk", cx - 100, height / 2 + 13, 0xAAAAAA);
        context.drawTextWithShadow(textRenderer,
                "Skanowanie: " + (PotionMarketClient.scanning ? "WŁĄCZONE (I)" : "WYŁĄCZONE (I)"),
                cx - 100, height / 2 + 90, 0xFFFFFF);
        context.drawTextWithShadow(textRenderer,
                "Analizuje tylko aktualnie otwarte GUI; bez automatycznych kliknięć.",
                cx - 145, height / 2 + 105, 0xAAAAAA);
    }

    @Override
    public boolean shouldPause() { return false; }
}
