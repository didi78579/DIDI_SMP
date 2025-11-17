package cjs.DIDI_SMP.listeners;

import cjs.DIDI_SMP.DIDI_SMP;
import cjs.DIDI_SMP.managers.ShopManager;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ShopListener implements Listener {

    private final ShopManager shopManager;

    public ShopListener(ShopManager shopManager) {
        this.shopManager = shopManager;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getInventory().getHolder() != shopManager) {
            return; // 상점 GUI가 아니면 무시
        }

        event.setCancelled(true); // 플레이어가 아이템을 가져가지 못하도록 막음

        Player player = (Player) event.getWhoClicked();
        ItemStack clickedItem = event.getCurrentItem();

        if (clickedItem == null || clickedItem.getType() == Material.AIR) {
            return;
        }

        // 아이템 이름과 가격 정보 파싱 (예시)
        // 실제로는 NBT 태그 등을 사용하는 것이 더 안정적입니다.
        String itemName = PlainTextComponentSerializer.plainText().serialize(clickedItem.displayName());
        double price = 0;
        try {
            String priceString = PlainTextComponentSerializer.plainText().serialize(clickedItem.lore().get(clickedItem.lore().size() - 1));
            price = Double.parseDouble(priceString.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            player.sendMessage("§c아이템 가격 정보를 읽어오는 데 실패했습니다.");
            return;
        }

        Economy econ = DIDI_SMP.getEconomy();
        if (econ.getBalance(player) < price) {
            player.sendMessage("§c돈이 부족합니다.");
            return;
        }

        EconomyResponse r = econ.withdrawPlayer(player, price);
        if (r.transactionSuccess()) {
            player.getInventory().addItem(new ItemStack(clickedItem.getType(), 1));
            player.sendMessage("§a" + itemName + "§a을(를) " + price + "원에 구매했습니다.");
            player.updateInventory();
        } else {
            player.sendMessage("§c구매에 실패했습니다: " + r.errorMessage);
        }
    }
}