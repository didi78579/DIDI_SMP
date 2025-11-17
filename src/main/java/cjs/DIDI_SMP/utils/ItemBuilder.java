package cjs.DIDI_SMP.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ItemStack을 쉽게 생성하기 위한 빌더 클래스입니다.
 */
public class ItemBuilder {

    private final ItemStack itemStack;
    private final ItemMeta itemMeta;
    private final List<Component> lore = new ArrayList<>();

    public ItemBuilder(Material material) {
        this.itemStack = new ItemStack(material);
        this.itemMeta = itemStack.getItemMeta();
    }

    public ItemBuilder withName(String name) {
        itemMeta.displayName(Component.text(name).decoration(TextDecoration.ITALIC, false));
        return this;
    }

    public ItemBuilder withLore(String... lines) {
        for (String line : lines) {
            lore.add(Component.text(line).color(NamedTextColor.GRAY).decoration(TextDecoration.ITALIC, false));
        }
        return this;
    }

    public ItemBuilder withPrice(double price) {
        lore.add(Component.text("")); // 공백 한 줄 추가
        lore.add(Component.text("§f가격: §e" + price + "원").decoration(TextDecoration.ITALIC, false));
        return this;
    }

    public ItemStack build() {
        itemMeta.lore(lore);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}