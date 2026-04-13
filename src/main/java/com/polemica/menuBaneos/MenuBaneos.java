package com.polemica.menuBaneos;

import com.polemica.menuBaneos.commands.ComandoCastigar;
import com.polemica.menuBaneos.listeners.MenuListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class MenuBaneos extends JavaPlugin {

    @Override
    public void onEnable() {
        // registramos comando
        getCommand("castigar").setExecutor(new ComandoCastigar());
        //registro el evento (el Vigilante)
        getServer().getPluginManager().registerEvents(new MenuListener(), this);

        Bukkit.getConsoleSender().sendMessage("§b---------------------------------");
        Bukkit.getConsoleSender().sendMessage("§6§lMenuBaneos §factivado correctamente");
        Bukkit.getConsoleSender().sendMessage("§7Desarrollado por: §b§lDereek");
        Bukkit.getConsoleSender().sendMessage("§b---------------------------------");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
