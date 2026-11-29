package dev.hidechat;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class HideChatClient implements ClientModInitializer {
	/** True while the chat is hidden. Read by the ChatHud mixin. */
	public static boolean chatHidden = false;

	private static KeyBinding toggleKey;

	@Override
	public void onInitializeClient() {
		KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("hidechat", "main"));

		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.hidechat.toggle",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_M,
				category
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.wasPressed()) {
				chatHidden = !chatHidden;
				if (client.player != null) {
					// Action bar (overlay) message, so it is not added to the chat itself.
					client.player.sendMessage(
							Text.literal(chatHidden ? "Chat hidden" : "Chat shown"), true);
				}
			}
		});
	}
}
