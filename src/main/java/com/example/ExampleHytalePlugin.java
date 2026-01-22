package com.example;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import javax.annotation.Nonnull;

public class ExampleHytalePlugin extends JavaPlugin {

    public ExampleHytalePlugin(@Nonnull JavaPluginInit init) {
        super(init);
        HytaleLogger.forEnclosingClass().atInfo().log("My plugin is working!");
    }
}