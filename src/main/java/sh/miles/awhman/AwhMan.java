package sh.miles.awhman;

import org.bukkit.plugin.java.JavaPlugin;

public final class AwhMan extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new CreeperPuffListener(this), this);
    }
}
