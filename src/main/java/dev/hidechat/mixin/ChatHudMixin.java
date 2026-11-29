package dev.hidechat.mixin;

import dev.hidechat.HideChatClient;
import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public class ChatHudMixin {
	/**
	 * Skip drawing the chat history while hidden. Messages are still received and
	 * stored, so they reappear when you toggle the chat back on. The chat input box
	 * (ChatScreen) is separate, so you can still open it and type messages/commands.
	 *
	 * The target is matched by name only and the handler takes no arguments, so this
	 * keeps working even if Mojang changes render()'s parameter list between versions.
	 * All overloads of ChatHud.render return void, so cancelling is safe.
	 */
	@Inject(method = "render", at = @At("HEAD"), cancellable = true)
	private void hidechat$skipRender(CallbackInfo ci) {
		if (HideChatClient.chatHidden) {
			ci.cancel();
		}
	}
}
