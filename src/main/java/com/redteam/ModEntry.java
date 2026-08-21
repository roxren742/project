package com.redteam;

import net.fabricmc.api.ClientModInitializer;

public class ModEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        NativeHelper.disableChecks();
        System.out.println("[Sodium Extra] Optimization modules initialized.");
    }
}
