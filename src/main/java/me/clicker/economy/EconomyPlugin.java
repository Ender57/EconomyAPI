package me.clicker.economy;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import javax.annotation.Nonnull;

public class EconomyPlugin extends JavaPlugin {
    public EconomyPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    /**
     * Returns the Economy API instance.
     *
     * @return the Economy API, or null if the economy plugin is not loaded/enabled
     */
    public static Economy getEconomy() {
        return null;
    }
}