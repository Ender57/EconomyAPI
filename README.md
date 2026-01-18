# EconomyAPI - Economy Plugin API for Hytale Plugins

EconomyAPI is the public API for **Economy** plugin on Hytale.
Use this to integrate with the economy system without bundling the full plugin.

---

## For Developers
This repository contains **API only** (interfaces + response objects).
The implementation is provided by the **Economy** plugin at runtime.

---

## Implementing / Using EconomyAPI
Example: Using the Economy API in your plugin
```java
package com.example.plugin;

import me.clicker.economy.Economy;
import me.clicker.economy.EconomyPlugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;

import javax.annotation.Nonnull;
import java.util.logging.Level;

public class ExamplePlugin extends JavaPlugin {

    private Economy econ = null;
    private HytaleLogger logger;

    public PluginLoadTest(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    public void setup() {
        this.logger = getLogger();
        this.econ = EconomyPlugin.getEconomy();
        getEventRegistry().register(PlayerConnectEvent.class, this::onPlayerJoin);
    }

    @Override
    public void shutdown() {
        // ...
    }

    public void onPlayerJoin(PlayerConnectEvent e) {
        ecoTest(e.getPlayerRef());
    }

    public static void ecoTest(PlayerRef playerRef) {
        logger.at(Level.INFO).log("==== [EcoTest] START ====");

        if (playerRef == null) {
            logger.at(Level.WARNING).log("[EcoTest] playerRef is null");
            logger.at(Level.INFO).log("==== [EcoTest] END ====");
            return;
        }

        var uuid = playerRef.getUuid();
        var name = playerRef.getUsername();

        logger.at(Level.INFO).log("[EcoTest] player=" + name + " (" + uuid + ")");

        // getCurrencySymbol()
        logger.at(Level.INFO).log("[EcoTest] getCurrencySymbol -> " + econ.getCurrencySymbol());

        // format()
        double[] formatValues = {0, 1, 12.34, 999, 1000, 1500, 2_500_000, 1_000_000_000, -10, -12345.67};

        for (double v : formatValues) {
            logger.at(Level.INFO).log("[EcoTest] format(" + v + ", false) -> " + econ.format(v, false));
            logger.at(Level.INFO).log("[EcoTest] format(" + v + ", true ) -> " + econ.format(v, true));
        }

        // parseFormatted()
        String[] parseTests = {"$1k", "1k", "$2.5m", "1,000", "-$10b", "0", "  5k  ", "abc", "", null};

        for (String s : parseTests) {
            try {
                logger.at(Level.INFO).log("[EcoTest] parseFormatted(" + s + ") -> " + econ.parseFormatted(s));
            } catch (Exception e) {
                logger.at(Level.INFO).log("[EcoTest] parseFormatted(" + s + ") -> ERROR: " + e.getClass().getSimpleName());
            }
        }

        // getBalance()
        logger.at(Level.INFO).log("[EcoTest] getBalance(UUID) -> " + econ.getBalance(uuid));
        logger.at(Level.INFO).log("[EcoTest] getBalance(String) -> " + econ.getBalance(name));
        logger.at(Level.INFO).log("[EcoTest] getBalance(PlayerRef) -> " + econ.getBalance(playerRef));

        // has()
        double[] hasTests = {0, 1, 10, 999999999};

        for (double amt : hasTests) {
            logger.at(Level.INFO).log("[EcoTest] has(UUID, " + amt + ") -> " + econ.has(uuid, amt));
            logger.at(Level.INFO).log("[EcoTest] has(String, " + amt + ") -> " + econ.has(name, amt));
            logger.at(Level.INFO).log("[EcoTest] has(PlayerRef, " + amt + ") -> " + econ.has(playerRef, amt));
        }

        // deposit / withdraw
        double[] ops = {1, 5, 100};

        for (double amt : ops) {
            var r = econ.deposit(uuid, amt);
            logger.at(Level.INFO).log("[EcoTest] deposit(" + amt + ") -> success=" + r.isSuccess() + ", balance=" + r.balance());
        }

        for (double amt : ops) {
            var r = econ.withdraw(uuid, amt);
            logger.at(Level.INFO).log("[EcoTest] withdraw(" + amt + ") -> success=" + r.isSuccess() + ", balance=" + r.balance());
        }

        logger.at(Level.INFO).log("[EcoTest] FINAL BALANCE -> " + econ.getBalance(uuid));
        logger.at(Level.INFO).log("==== [EcoTest] END ====");
    }
}
```

## License
Copyright (C) 2026 Ender57

Economy is free software: you can redistribute it and/or modify it under the terms of the GNU Lesser General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.

Economy is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.

You should have received a copy of the GNU Lesser General Public License with Economy. If not, see http://www.gnu.org/licenses/.