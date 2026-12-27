
package com.turkcraft.nexor;

import java.util.Arrays;
import java.util.UUID;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.java.JavaPlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

public class NexorPlugin extends JavaPlugin implements Listener {

    private static final String PREFIX =
            ChatColor.AQUA + "[NEXOR] " + ChatColor.GRAY;

    private static final String INSTAGRAM =
            "https://ig.me/j/AbakI4BaO1ohazbC/";

    private final Set<UUID> rankSearch =
            ConcurrentHashMap.newKeySet();

    private LuckPerms luckPerms;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);

        try {
            luckPerms = LuckPermsProvider.get();
        } catch (IllegalStateException e) {
            getLogger().warning("LuckPerms bulunamadi!");
        }

        getLogger().info("NEXOR v1.1.1 aktif! TurkCraft hazir.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NEXOR kapatildi.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        player.sendMessage(PREFIX + "Merhaba "
                + ChatColor.AQUA + player.getName()
                + ChatColor.GRAY + "! NEXOR aktif.");
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (!command.getName().equalsIgnoreCase("nexor")) {
            return false;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Bu komut oyuncular icindir.");
            return true;
        }

        openMainMenu(player);
        return true;
    }

    private ItemStack item(
            Material material,
            String name,
            String... lore
    ) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();

        meta.setDisplayName(ChatColor.AQUA + name);
        meta.setLore(Arrays.asList(lore));
        stack.setItemMeta(meta);

        return stack;
    }

    private void openMainMenu(Player player) {
        MenuHolder holder = new MenuHolder();

        Inventory inv = Bukkit.createInventory(
                holder, 27, ChatColor.DARK_AQUA + "NEXOR BOT"
        );

        holder.setInventory(inv);

        ItemStack glass = new ItemStack(
                Material.BLACK_STAINED_GLASS_PANE
        );

        ItemMeta glassMeta = glass.getItemMeta();
        glassMeta.setDisplayName(" ");
        glass.setItemMeta(glassMeta);

        for (int i = 0; i < 27; i++) {
            inv.setItem(i, glass);
        }

        inv.setItem(4, item(
                Material.NETHER_STAR,
                "MERHABA, BEN NEXOR BOT",
                ChatColor.GRAY + "TurkCraft AI Assistant"
        ));

        inv.setItem(10, item(
                Material.BOOK,
                "REHBER",
                "TurkCraft yardim merkezi"
        ));

        inv.setItem(12, item(
                Material.IRON_SWORD,
                "OYUNLAR",
                "Oyun modlarini kesfet"
        ));

        inv.setItem(14, item(
                Material.PLAYER_HEAD,
                "OYUNCULAR",
                "Cevrimici oyuncular"
        ));

        inv.setItem(16, item(
                Material.PAPER,
                "INSTAGRAM",
                "Instagram toplulugumuz"
        ));

        inv.setItem(22, item(
                Material.NAME_TAG,
                "OYUNCU RANK ARA",
                "Oyuncu adini yazarak",
                "rutbesini sorgula"
        ));

        player.openInventory(inv);
    }

    private void openGuide(Player player) {
        MenuHolder holder = new MenuHolder();

        Inventory inv = Bukkit.createInventory(
                holder, 27, ChatColor.DARK_AQUA + "NEXOR REHBER"
        );

        holder.setInventory(inv);

        inv.setItem(10, item(
                Material.BOOK,
                "SUNUCU KURALLARI",
                "1. Kufur yasak.",
                "2. Spam yasak.",
                "3. Hile yasak.",
                "4. Reklam yasak.",
                "5. Oyunculari rahatsiz etmek yasak.",
                "6. Yetkililere saygisizlik yasak.",
                "7. Bug kullanarak avantaj saglamak yasak."
        ));

        inv.setItem(12, item(
                Material.COMPASS,
                "KAYIT VE GIRIS",
                "Sunucuya giris yardimi"
        ));

        inv.setItem(14, item(
                Material.IRON_SWORD,
                "BEDWARS",
                "BedWars oyun rehberi"
        ));

        inv.setItem(16, item(
                Material.GRASS_BLOCK,
                "SKYBLOCK / ONEBLOCK",
                "Ada oyunlari"
        ));

        inv.setItem(22, item(
                Material.ARROW,
                "ANA MENUYE DON"
        ));

        player.openInventory(inv);
    }

    private void openGames(Player player) {
        MenuHolder holder = new MenuHolder();

        Inventory inv = Bukkit.createInventory(
                holder, 27, ChatColor.DARK_AQUA + "NEXOR OYUNLAR"
        );

        holder.setInventory(inv);

        inv.setItem(10, item(
                Material.IRON_SWORD,
                "BEDWARS",
                "Takimlarla savas!"
        ));

        inv.setItem(12, item(
                Material.GRASS_BLOCK,
                "SKYBLOCK",
                "Kendi adani gelistir!"
        ));

        inv.setItem(14, item(
                Material.DIAMOND_BLOCK,
                "ONEBLOCK",
                "Tek bloktan basla!"
        ));

        inv.setItem(16, item(
                Material.OAK_SAPLING,
                "SURVIVAL",
                "Survival dunyasina git!",
                ChatColor.GREEN + "Tiklayarak katil"
        ));

        inv.setItem(22, item(
                Material.ARROW,
                "ANA MENUYE DON"
        ));

        player.openInventory(inv);
    }

    private void openPlayers(Player player) {
        MenuHolder holder = new MenuHolder();

        Inventory inv = Bukkit.createInventory(
                holder, 54, ChatColor.DARK_AQUA + "NEXOR OYUNCULAR"
        );

        holder.setInventory(inv);

        int slot = 0;

        for (Player target : Bukkit.getOnlinePlayers()) {
            if (slot >= 45) break;

            ItemStack head = new ItemStack(Material.PLAYER_HEAD);

            SkullMeta meta = (SkullMeta) head.getItemMeta();

            meta.setOwningPlayer(target);
            meta.setDisplayName(ChatColor.AQUA + target.getName());

            meta.setLore(Arrays.asList(
                    ChatColor.GRAY + "Bilgilerini gormek icin tikla"
            ));

            head.setItemMeta(meta);
            inv.setItem(slot++, head);
        }

        inv.setItem(49, item(
                Material.ARROW,
                "ANA MENUYE DON"
        ));

        player.openInventory(inv);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getView().getTopInventory()
                .getHolder() instanceof MenuHolder)) {
            return;
        }

        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) return;

        if (event.getClickedInventory() == null ||
                event.getClickedInventory()
                != event.getView().getTopInventory()) return;

        int slot = event.getRawSlot();
        String title = event.getView().getTitle();

        if (title.contains("NEXOR BOT")) {
            switch (slot) {
                case 10 -> openGuide(player);
                case 12 -> openGames(player);
                case 14 -> openPlayers(player);

                case 16 -> {
                    player.sendMessage(
                            PREFIX + "Instagram baglantisi:"
                    );

                    player.sendMessage(
                            Component.text(ChatColor.AQUA + INSTAGRAM)
                                    .clickEvent(
                                            ClickEvent.openUrl(INSTAGRAM)
                                    )
                    );
                }

                case 22 -> {
                    player.closeInventory();

                    rankSearch.add(player.getUniqueId());

                    player.sendMessage(
                            PREFIX + "Rankini aramak istedigin oyuncunun adini yaz."
                    );

                    player.sendMessage(
                            PREFIX + "Iptal etmek icin: iptal"
                    );
                }
            }

        } else if (title.contains("NEXOR OYUNLAR")) {

            if (slot == 22) {
                openMainMenu(player);
                return;
            }

            if (slot == 16) {
                World world = Bukkit.getWorld("smp");

                if (world == null) {
                    player.sendMessage(
                            PREFIX + ChatColor.RED
                                    + "smp dunyasi bulunamadi!"
                    );
                    return;
                }

                player.closeInventory();

                player.teleport(world.getSpawnLocation());

                player.sendMessage(
                        PREFIX + ChatColor.GREEN
                                + "Survival dunyasina hos geldin!"
                );
            }

        } else if (title.contains("NEXOR REHBER")) {

            if (slot == 22) {
                openMainMenu(player);
            }

        } else if (title.contains("NEXOR OYUNCULAR")) {

            if (slot == 49) {
                openMainMenu(player);
            } else {
                ItemStack clicked = event.getCurrentItem();

                if (clicked != null &&
                        clicked.getType() == Material.PLAYER_HEAD) {

                    String name = ChatColor.stripColor(
                            clicked.getItemMeta().getDisplayName()
                    );

                    player.closeInventory();
                    lookupRank(player, name);
                }
            }
        }
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();

        if (!rankSearch.remove(player.getUniqueId())) return;

        event.setCancelled(true);

        String name = event.getMessage().trim();

        Bukkit.getScheduler().runTask(this, () -> {

            if (name.equalsIgnoreCase("iptal")) {
                player.sendMessage(
                        PREFIX + "Arama iptal edildi."
                );
                return;
            }

            if (!name.matches("[a-zA-Z0-9_]{3,16}")) {
                player.sendMessage(
                        PREFIX + "Gecersiz oyuncu adi."
                );
                return;
            }

            lookupRank(player, name);
        });
    }

    private void lookupRank(Player viewer, String name) {
        if (luckPerms == null) {
            viewer.sendMessage(
                    PREFIX + "LuckPerms bulunamadi."
            );
            return;
        }

        viewer.sendMessage(
                PREFIX + name + " araniyor..."
        );

        luckPerms.getUserManager()
                .lookupUniqueId(name)
                .thenAccept(uuid -> {

                    if (uuid == null) {
                        Bukkit.getScheduler().runTask(this, () ->
                                viewer.sendMessage(
                                        PREFIX + "Oyuncu bulunamadi."
                                )
                        );
                        return;
                    }

                    luckPerms.getUserManager()
                            .loadUser(uuid)
                            .thenAccept(user -> {

                                String group = user.getPrimaryGroup();

                                String prefix = user.getCachedData()
                                        .getMetaData()
                                        .getPrefix();

                                Bukkit.getScheduler().runTask(this, () -> {

                                    viewer.sendMessage(
                                            ChatColor.DARK_AQUA
                                                    + "===== NEXOR ====="
                                    );

                                    viewer.sendMessage(
                                            ChatColor.GRAY + "Oyuncu: "
                                                    + ChatColor.AQUA + name
                                    );

                                    viewer.sendMessage(
                                            ChatColor.GRAY + "Rank: "
                                                    + ChatColor.GOLD + group
                                    );

                                    if (prefix != null) {
                                        viewer.sendMessage(
                                                ChatColor.GRAY + "Prefix: "
                                                        + prefix
                                        );
                                    }

                                    viewer.sendMessage(
                                            ChatColor.DARK_AQUA
                                                    + "================"
                                    );
                                });
                            });
                })
                .exceptionally(error -> {

                    Bukkit.getScheduler().runTask(this, () ->
                            viewer.sendMessage(
                                    PREFIX + "Rank sorgusunda hata olustu."
                            )
                    );

                    return null;
                });
    }

    private static class MenuHolder implements InventoryHolder {

        private Inventory inventory;

        public void setInventory(Inventory inventory) {
            this.inventory = inventory;
        }

        @Override
        public Inventory getInventory() {
            return inventory;
        }
    }
}
