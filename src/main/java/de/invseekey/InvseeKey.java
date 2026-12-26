package de.invseekey;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class InvseeKey implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.invseekey.invsee", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V, KeyBinding.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) {
                if (client.player == null) return;
                if (client.targetedEntity instanceof PlayerEntity target) {
                    String name = target.getNameForScoreboard();
                    client.player.sendMessage(Text.literal("Invsee: " + name), true);
                    client.player.networkHandler.sendChatCommand("invsee " + name);
                } else {
                    client.player.sendMessage(Text.literal("Kein Spieler anvisiert"), true);
                }
            }
        });
    }
}
