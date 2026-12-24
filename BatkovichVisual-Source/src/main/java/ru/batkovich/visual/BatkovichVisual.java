package ru.batkovich.visual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class BatkovichVisual implements ClientModInitializer {
    private static final int INK = 0xE9111420;
    private static final int PANEL = 0xE91B2030;
    private static final int MUTED = 0xFF9AA6BC;
    private static final int WHITE = 0xFFF0F3FA;
    private static final int MINT = 0xFF8AF0D0;
    private static boolean visible = true;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.batkovichvisual.toggle_hud",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O,
                KeyBinding.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) visible = !visible;
        });
        HudRenderCallback.EVENT.register((context, tickCounter) -> render(context, MinecraftClient.getInstance()));
    }

    private static void render(net.minecraft.client.gui.DrawContext draw, MinecraftClient client) {
        if (!visible || client.player == null || client.world == null) return;

        int x = 14;
        int y = 14;
        int width = 168;
        int height = 72;
        draw.fill(x + 3, y + 4, x + width + 3, y + height + 4, 0x55000000);
        draw.fill(x, y, x + width, y + height, INK);
        draw.fill(x, y, x + 2, y + height, MINT);
        draw.fill(x + 10, y + 10, x + 30, y + 30, PANEL);
        draw.drawText(client.textRenderer, Text.literal("B"), x + 16, y + 16, MINT, false);
        draw.drawText(client.textRenderer, Text.literal("BATKOVICH"), x + 37, y + 10, WHITE, false);
        draw.drawText(client.textRenderer, Text.literal("VISUAL  /  01"), x + 37, y + 22, MUTED, false);
        draw.fill(x + 10, y + 39, x + width - 10, y + 40, 0x553B465A);

        int px = (int) Math.floor(client.player.getX());
        int py = (int) Math.floor(client.player.getY());
        int pz = (int) Math.floor(client.player.getZ());
        String position = String.format("%d  %d  %d", px, py, pz);
        String fps = client.getCurrentFps() + " FPS";
        draw.drawText(client.textRenderer, Text.literal(position), x + 11, y + 49, WHITE, false);
        draw.drawText(client.textRenderer, Text.literal(fps), x + width - 11 - client.textRenderer.getWidth(fps), y + 49, MINT, false);

        draw.drawText(client.textRenderer, Text.literal("BATKOVICH VISUAL  ·  O"),
                client.getWindow().getScaledWidth() - 125, 12, 0xBFFFFFFF, false);
    }
}
