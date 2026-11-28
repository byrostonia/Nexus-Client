package dev.nexus.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import net.minecraft.util.Identifier;

public final class NexusClient implements ClientModInitializer {
    public static final String MOD_ID = "nexus";
    public static boolean hudEnabled = true;

    private static KeyBinding openGuiKey;
    private static KeyBinding toggleHudKey;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category =
        KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));
        
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
        "key.nexus.open_gui",
        InputUtil.Type.KEYSYM,
        GLFW.GLFW_KEY_PERIOD,
        category
        ));
        toggleHudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
        "key.nexus.toggle_hud",
        InputUtil.Type.KEYSYM,
        GLFW.GLFW_KEY_RIGHT_CONTROL,
        category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new NexusScreen());
                } else if (client.currentScreen instanceof NexusScreen) {
                    client.setScreen(null);
                }
            }
            while (toggleHudKey.wasPressed()) {
                hudEnabled = !hudEnabled;
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (!hudEnabled) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            int x = 8;
            int y = 8;
            drawContext.fill(x - 4, y - 4, x + 116, y + 34, 0xA8171424);
            drawContext.drawText(client.textRenderer, Text.literal("NEXUS")
                    .styled(style -> style.withColor(0xB58CFF).withBold(true)), x, y, 0xFFFFFF, true);
            drawContext.drawText(client.textRenderer, Text.literal("HUD  •  " + (hudEnabled ? "ON" : "OFF")),
                    x, y + 13, 0xFFE6E6E6, true);
        });
    }
}
