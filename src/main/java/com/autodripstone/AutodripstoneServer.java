package com.autodripstone;

import net.fabricmc.api.DedicatedServerModInitializer;

public class AutodripstoneServer implements DedicatedServerModInitializer {
    @Override
    public void onInitializeServer() {
        CommandLogger.init();
    }
}
