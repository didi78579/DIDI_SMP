package cjs.DIDI_SMP.managers;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

public class ShopManager implements InventoryHolder {

    private final Inventory shopInventory;

    public ShopManager() {
        shopInventory = Bukkit.createInventory(this, 27, Component.text("§x§0§0§b§c§f§f상점"));
        initializeItems();
    }

    private void initializeItems() {
        // 예시 아이템: 다이아몬드 구매
        shopInventory.setItem(11, createShopItem(Material.DIAMOND,
                "§b다이아몬드",
                100.0,
                "클릭하여 다이아몬드를 구매합니다."));

        // 예시 아이템: 황금사과 구매
        shopInventory.setItem(15, createShopItem(Material.GOLDEN_APPLE,
                "§e황금 사과",
                50.0,
                "클릭하여 황금 사과를 구매합니다."));
    }

    private ItemStack createShopItem(Material material, String name, double price, String... lore) {
        ItemStack item = new ItemStack(material, 1);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(name));
        List<Component> loreList = Arrays.stream(lore).map(l -> Component.text(l).color(NamedTextColor.GRAY)).toList();
        meta.lore(loreList);
        meta.lore(List.of(Component.text(""), Component.text("§f가격: §e" + price + "원")));
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public @NotNull Inventory getInventory() {
        return shopInventory;
    }
}