package net.mcskittle;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Text.literal("McSkittle Client"));
    }

    @Override
    protected void init() {
        int w = 140, h = 20, gap = 4;
        int startY = height / 2 - (ModuleManager.ALL.size() * (h + gap)) / 2 + 10;
        int x = width / 2 - w / 2;
        int i = 0;
        for (Module m : ModuleManager.ALL) {
            int y = startY + i++ * (h + gap);
            addDrawableChild(ButtonWidget.builder(label(m), btn -> {
                m.toggle();
                btn.setMessage(label(m));
            }).dimensions(x, y, w, h).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
            .dimensions(x, startY + i * (h + gap) + 6, w, h).build());
    }

    private static Text label(Module m) {
        return Text.literal(m.name + ": " + (m.enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        String title = "McSkittle Client";
        int tw = textRenderer.getWidth(title);
        Rainbow.draw(ctx, textRenderer, title, width / 2 - tw / 2, 24, 0f);
        String sub = "Taste the rainbow";
        int sw = textRenderer.getWidth(sub);
        Rainbow.draw(ctx, textRenderer, sub, width / 2 - sw / 2, 38, 0.5f);
    }

    @Override
    public boolean shouldPause() { return false; }
}
