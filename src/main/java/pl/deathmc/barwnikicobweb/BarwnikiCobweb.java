package pl.deathmc.barwnikicobweb;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Tool;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.TypedKey;
import io.papermc.paper.registry.set.RegistrySet;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.util.TriState;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class BarwnikiCobweb extends JavaPlugin {

    private static final Material[] DYES = {
            Material.WHITE_DYE,
            Material.ORANGE_DYE,
            Material.MAGENTA_DYE,
            Material.LIGHT_BLUE_DYE,
            Material.YELLOW_DYE,
            Material.LIME_DYE,
            Material.PINK_DYE,
            Material.GRAY_DYE,
            Material.LIGHT_GRAY_DYE,
            Material.CYAN_DYE,
            Material.PURPLE_DYE,
            Material.BLUE_DYE,
            Material.BROWN_DYE,
            Material.GREEN_DYE,
            Material.RED_DYE,
            Material.BLACK_DYE
    };

    private static final Tool COBWEB_TOOL = Tool.tool()
            .defaultMiningSpeed(1.0F)
            .damagePerBlock(0)
            .addRule(Tool.rule(
                    RegistrySet.keySet(
                            RegistryKey.BLOCK,
                            TypedKey.create(RegistryKey.BLOCK, Key.key("minecraft:cobweb"))
                    ),
                    15.0F,
                    TriState.TRUE
            ))
            .build();

    @Override
    public void onEnable() {
        // Co 5 ticków sprawdza ekwipunki, żeby obsłużyć również barwniki
        // zdobyte z innych pluginów, skrzynek i nagród.
        getServer().getScheduler().runTaskTimer(this, () -> {
            for (Player player : getServer().getOnlinePlayers()) {
                updateInventory(player);
            }
        }, 1L, 5L);

        getLogger().info("Uruchomiono! Wszystkie 16 barwnikow niszcza pajeczyny jak miecz.");
    }

    private void updateInventory(Player player) {
        ItemStack[] contents = player.getInventory().getContents();

        for (int slot = 0; slot < contents.length; slot++) {
            ItemStack item = contents[slot];

            if (item == null || item.getType().isAir() || !isDye(item.getType())) {
                continue;
            }

            // Nie nadpisuj komponentu, jeśli inny plugin już ustawił własny.
            if (item.getData(DataComponentTypes.TOOL) == null) {
                item.setData(DataComponentTypes.TOOL, COBWEB_TOOL);
                player.getInventory().setItem(slot, item);
            }
        }
    }

    private boolean isDye(Material material) {
        for (Material dye : DYES) {
            if (material == dye) {
                return true;
            }
        }
        return false;
    }
}
