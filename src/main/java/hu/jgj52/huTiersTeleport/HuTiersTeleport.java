package hu.jgj52.huTiersTeleport;

import hu.jgj52.huTiersMessenger.Messenger;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public final class HuTiersTeleport extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        Messenger.listen("teleport", message -> Bukkit.getScheduler().runTask(this, () -> {
            String[] args = message.split(" ");
            Player player = Bukkit.getPlayer(UUID.fromString(args[0]));
            Player target = Bukkit.getPlayer(UUID.fromString(args[1]));
            if (player == null || target == null) return;
            player.teleport(target);
        }));
        // big plugin
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
