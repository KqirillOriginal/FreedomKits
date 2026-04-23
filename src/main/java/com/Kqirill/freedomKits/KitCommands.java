package com.Kqirill.freedomKits;

import com.mojang.brigadier.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class KitCommands implements CommandExecutor
{


    @Override
    public boolean onCommand(@NotNull CommandSender sender, org.bukkit.command.@NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!(sender instanceof Player player))
        {
            return false;
        }
        KitManager kits = new KitManager();
        if (cmd.getName().equalsIgnoreCase("kit"))
        {
            if (args.length == 0)
            {
                player.sendMessage("Usage: /kit <kitname>");
                return true;
            }
            String kitName = args[0];
            kits.giveKit(player, kitName);
        }
        return true;
    }
}

