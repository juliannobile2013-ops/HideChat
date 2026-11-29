package dev.hidechat.mixin;

import dev.hidechat.HideChatClient;
import net.minecraft.client.gui.DrawContext;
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
	 */
	@Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIIZ)V", at = @At("HEAD"), cancellable = true)
	private void hidechat$skipRender(DrawContext context, int currentTick, int mouseX, int mouseY, boolean focused, CallbackInfo ci) {
		if (HideChatClient.chatHidden) {
			ci.cancel();
		}
	}
}
