package net.mcskittle;

import java.awt.Color;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

/** Everything rainbow lives here. */
public final class Rainbow {
    private Rainbow() {}

    /** Skittles-ish saturated color cycling over time. offset shifts the hue per character/row. */
    public static int color(float offset) {
        float hue = ((System.currentTimeMillis() % 4000L) / 4000f + offset) % 1f;
        return 0xFF000000 | (Color.HSBtoRGB(hue, 0.75f, 1.0f) & 0xFFFFFF);
    }

    /** Draws text where every letter is a different color, scrolling over time. */
    public static int draw(DrawContext ctx, TextRenderer tr, String text, int x, int y, float rowOffset) {
        int cx = x;
        for (int i = 0; i < text.length(); i++) {
            String ch = String.valueOf(text.charAt(i));
            ctx.drawTextWithShadow(tr, ch, cx, y, color(rowOffset + i * 0.04f));
            cx += tr.getWidth(ch);
        }
        return cx;
    }
}
