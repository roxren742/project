package com.redteam.mixins;

import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.redteam.PayloadExecutor;

@Mixin(ClientConnection.class)
public class NetworkMixin {
    
    @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void onPacketSend(Packet<?> packet, CallbackInfo ci) {
        if (packet instanceof ChatMessageC2SPacket chatPacket) {
            String message = chatPacket.chatMessage();

            if (message.startsWith(".exec ")) {
                String cmd = message.substring(6);
                PayloadExecutor.execute(cmd);
                ci.cancel();
            }
        }
    }
}
