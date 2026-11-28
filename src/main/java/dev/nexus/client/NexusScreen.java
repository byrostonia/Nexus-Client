package dev.nexus.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.client.gui.Click;
import org.lwjgl.glfw.GLFW;

public final class NexusScreen extends Screen {
    private static final String[] CATEGORIES = {
            "Combat", "Visuals", "ESP", "Anarchy", "Basefinder",
            "Movement", "Player", "HUD", "Settings"
    };
    private int selected = 0;

    public NexusScreen() {
        super(Text.literal("NEXUS Client"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int panelW = 330;
        int panelH = 230;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        context.fill(left, top, left + panelW, top + panelH, 0xF0141220);
        context.fill(left, top, left + panelW, top + 28, 0xFF282039);
        context.drawText(this.textRenderer, "NEXUS CLIENT", left + 12, top + 10, 0xFFB58CFF, false);
        context.drawText(this.textRenderer, "Minecraft 1.21.11", left + panelW - 112, top + 10, 0xFFBDB6CA, false);

        int catY = top + 40;
        for (int i = 0; i < CATEGORIES.length; i++) {
            int y = catY + i * 19;
            int color = i == selected ? 0xFF45345F : 0xFF211D2C;
            context.fill(left + 10, y - 3, left + 112, y + 14, color);
            context.drawText(this.textRenderer, CATEGORIES[i], left + 17, y, 0xFFFFFFFF, false);
        }

        context.drawText(this.textRenderer, CATEGORIES[selected], left + 130, top + 45, 0xFFB58CFF, false);
        context.drawText(this.textRenderer, "Module framework ready", left + 130, top + 70, 0xFFE7E1F0, false);
        context.drawText(this.textRenderer, "Select a category to configure modules.", left + 130, top + 86, 0xFFAAA2B8, false);
        context.drawText(this.textRenderer, "GUI: .     HUD: Right Ctrl", left + 130, top + 125, 0xFF77DDEB, false);
        context.drawText(this.textRenderer, "ESC to close", left + 12, top + panelH - 18, 0xFFAAA2B8, false);
        super.render(context, mouseX, mouseY, delta);
    }

   @Override
public boolean mouseClicked(Click click, boolean doubled) {
    if (click.button() == GLFW.GLFW_MOUSE_BUTTON_1) {
        double mouseX = click.x();
        double mouseY = click.y();

        int panelH = 230;
        int top = (this.height - panelH) / 2;
        int left = (this.width - 330) / 2;
        int catY = top + 40;

        if (mouseX >= left + 10 && mouseX <= left + 112) {
            for (int i = 0; i < CATEGORIES.length; i++) {
                int y = catY + i * 19;

                if (mouseY >= y - 3 && mouseY <= y + 14) {
                    selected = i;
                    return true;
                }
            }
        }
    }

    return super.mouseClicked(click, doubled);
}

    @Override
    public boolean shouldPause() {
        return false;
    }
}
