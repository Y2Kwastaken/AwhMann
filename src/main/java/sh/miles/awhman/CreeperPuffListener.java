package sh.miles.awhman;

import org.bukkit.Bukkit;
import org.bukkit.entity.Creeper;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.plugin.Plugin;

final class CreeperPuffListener implements Listener {

    private final Plugin plugin;

    CreeperPuffListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onExplosionPrime(ExplosionPrimeEvent event) {
        if (!event.isCancelled() || !(event.getEntity() instanceof Creeper creeper)) {
            return;
        }

        if (!creeper.isIgnited()) {
            return;
        }

        Bukkit.getScheduler().runTask(plugin, () -> {
            if (creeper.isValid() && !creeper.isIgnited()) {
                creeper.setIgnited(true);
            }
        });
    }
}
