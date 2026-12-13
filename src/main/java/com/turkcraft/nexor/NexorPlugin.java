
package com.turkcraft.nexor;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class NexorPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NEXOR aktif! TürkCraft korunuyor.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NEXOR kapatıldı.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        player.sendMessage("§a[NEXOR] §fTürkCraft'a hoş geldin, " 
                + player.getName() + "!");
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (command.getName().equalsIgnoreCase("nexor")) {
            sender.sendMessage("§a[NEXOR] §fSelam! Ben NEXOR.");
            sender.sendMessage("§a[NEXOR] §fBir hata varsa NEXOR halleder!");
            return true;
        }
        return false;
    }
}
