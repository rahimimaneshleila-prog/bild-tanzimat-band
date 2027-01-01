package ir.sazeh;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/** flat dark-blue buttons with a gold highlight, used by every screen of the mod */
public class Theme {
    static class Flat extends Button {
        Flat(int x, int y, int w, int h, Component text, OnPress press) { super(x, y, w, h, text, press, DEFAULT_NARRATION); }

        @Override
        public void renderWidget(GuiGraphics g, int mx, int my, float pt) {
            int x = getX(), y = getY(), x2 = x + getWidth(), y2 = y + getHeight();
            boolean hot = isHoveredOrFocused() && active;
            int edge = rainbow(x + y * 2, active ? 1f : 0.35f);
            g.fill(x, y, x2, y2, edge);
            int t = hot ? 2 : 1;
            g.fillGradient(x + t, y + t, x2 - t, y2 - t, hot ? 0xE0303050 : 0xF01B1B2A, 0xF00D0D16);
            g.fill(x + t, y2 - t - 2, x2 - t, y2 - t, edge & 0x90FFFFFF);
            g.drawCenteredString(Minecraft.getInstance().font, getMessage(), x + getWidth() / 2, y + (getHeight() - 8) / 2,
                    !active ? 0x77809A : hot ? rainbow(x + y * 2, 1f) & 0xFFFFFF : 0xFFFFFF);
        }
    }

    /** colour that travels across the screen like a keyboard light wave */
    static int rainbow(int offset, float brightness) {
        float hue = (System.currentTimeMillis() % 4000) / 4000f + offset / 600f;
        return 0xFF000000 | Mth.hsvToRgb(hue % 1f, 0.75f, brightness);
    }

    static Button button(String label, int x, int y, int w, int h, Button.OnPress press) {
        return new Flat(x, y, w, h, Component.literal(label), press);
    }

    static void background(GuiGraphics g, int w, int h) {
        g.fillGradient(0, 0, w, h, 0xE60B1022, 0xE61A1440);
        for (int x = 0; x < w; x += 4) {
            g.fill(x, 0, x + 4, 3, rainbow(x, 1f));
            g.fill(x, h - 3, x + 4, h, rainbow(x + 300, 1f));
        }
    }
}
