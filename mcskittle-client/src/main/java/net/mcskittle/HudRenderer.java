package net.mcskittle;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;

public final class HudRenderer {
    private HudRenderer() {}

    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        TextRenderer tr = mc.textRenderer;
        int y = 4;

        if (ModuleManager.WATERMARK.enabled) {
            Rainbow.draw(ctx, tr, "McSkittle Client", 4, y, 0f);
            y += 12;
        }
        if (ModuleManager.FPS.enabled) {
            Rainbow.draw(ctx, tr, "FPS: " + mc.getCurrentFps(), 4, y, 0.15f);
            y += 11;
        }
        if (ModuleManager.CPS.enabled) {
            Rainbow.draw(ctx, tr, "CPS: " + CpsTracker.left() + " | " + CpsTracker.right(), 4, y, 0.30f);
            y += 11;
        }
        if (ModuleManager.COORDS.enabled) {
            String c = String.format("XYZ: %.1f / %.1f / %.1f",
                mc.player.getX(), mc.player.getY(), mc.player.getZ());
            Rainbow.draw(ctx, tr, c, 4, y, 0.45f);
        }

        if (ModuleManager.KEYSTROKES.enabled) drawKeystrokes(ctx, mc, tr);
        if (ModuleManager.MODLIST.enabled) drawModuleList(ctx, mc, tr);
    }

    private static void drawModuleList(DrawContext ctx, MinecraftClient mc, TextRenderer tr) {
        List<Module> active = new ArrayList<>();
        for (Module m : ModuleManager.ALL) if (m.enabled) active.add(m);
        active.sort(Comparator.comparingInt((Module m) -> tr.getWidth(m.name)).reversed());

        int screenW = mc.getWindow().getScaledWidth();
        int y = 4;
        for (int i = 0; i < active.size(); i++) {
            String n = active.get(i).name;
            int w = tr.getWidth(n);
            int x = screenW - w - 4;
            int color = Rainbow.color(i * 0.1f);
            ctx.fill(x - 3, y - 1, screenW, y + 10, 0x90000000);
            ctx.fill(screenW - 1, y - 1, screenW, y + 10, color);
            ctx.drawTextWithShadow(tr, n, x, y, color);
            y += 11;
        }
    }

    private static void drawKeystrokes(DrawContext ctx, MinecraftClient mc, TextRenderer tr) {
        int size = 22, gap = 2;
        int baseX = 6;
        int baseY = mc.getWindow().getScaledHeight() - (size * 3 + gap * 3 + 6);

        key(ctx, tr, "W", mc.options.forwardKey, baseX + size + gap, baseY, size, 0.00f);
        key(ctx, tr, "A", mc.options.leftKey,    baseX,              baseY + size + gap, size, 0.20f);
        key(ctx, tr, "S", mc.options.backKey,    baseX + size + gap, baseY + size + gap, size, 0.40f);
        key(ctx, tr, "D", mc.options.rightKey,   baseX + (size + gap) * 2, baseY + size + gap, size, 0.60f);

        int by = baseY + (size + gap) * 2;
        int bw = (size * 3 + gap * 2 - gap) / 2;
        wideKey(ctx, tr, "LMB " + CpsTracker.left(),  mc.options.attackKey, baseX, by, bw, size, 0.7f);
        wideKey(ctx, tr, "RMB " + CpsTracker.right(), mc.options.useKey, baseX + bw + gap, by, bw, size, 0.85f);
    }

    private static void key(DrawContext ctx, TextRenderer tr, String label, KeyBinding kb,
                            int x, int y, int size, float hueOffset) {
        wideKey(ctx, tr, label, kb, x, y, size, size, hueOffset);
    }

    private static void wideKey(DrawContext ctx, TextRenderer tr, String label, KeyBinding kb,
                                int x, int y, int w, int h, float hueOffset) {
        int rainbow = Rainbow.color(hueOffset);
        boolean down = kb.isPressed();
        int bg = down ? (0xB0000000 | (rainbow & 0xFFFFFF)) : 0x90000000;
        ctx.fill(x, y, x + w, y + h, bg);
        // rainbow outline
        ctx.fill(x, y, x + w, y + 1, rainbow);
        ctx.fill(x, y + h - 1, x + w, y + h, rainbow);
        ctx.fill(x, y, x + 1, y + h, rainbow);
        ctx.fill(x + w - 1, y, x + w, y + h, rainbow);
        int tx = x + (w - tr.getWidth(label)) / 2;
        int ty = y + (h - 8) / 2;
        ctx.drawTextWithShadow(tr, label, tx, ty, down ? 0xFF000000 : 0xFFFFFFFF);
    }
}
