package com.Kqirill.freedomKits;

import org.bukkit.plugin.java.JavaPlugin;

public final class FreedomKits extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
    	getCommand("kit").setExecutor(new KitCommands());
    	getCommand("kits").setExecutor(new KitCommands());
    	getCommand("reloadkits").setExecutor(new ReloadKitsCommand());
    	KitManager.loadKits(this);
    	getLogger().info("FreedomKits has been enabled!");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
