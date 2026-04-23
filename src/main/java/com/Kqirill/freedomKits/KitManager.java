package com.Kqirill.freedomKits;

import org.bukkit.Material;
import org.bukkit.block.ShulkerBox;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class KitManager {
    public void giveKit(Player player, String kitName) {
        switch (kitName.toLowerCase()) {
            case "sword" -> kitSword(player);
            case "uhc" -> kitUHC(player);

            default -> player.sendMessage("Kit not found: " + kitName);
        }
    }

    void kitSword(Player player) {
        ItemStack shulker = new ItemStack(Material.SHULKER_BOX);
        BlockStateMeta meta = (BlockStateMeta) shulker.getItemMeta();
        ShulkerBox shulkerBox = (ShulkerBox) meta.getBlockState();

        ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
        ItemStack helmet = new ItemStack(Material.DIAMOND_HELMET);
        ItemStack chestplate = new ItemStack(Material.DIAMOND_CHESTPLATE);
        ItemStack leggings = new ItemStack(Material.DIAMOND_LEGGINGS);
        ItemStack boots = new ItemStack(Material.DIAMOND_BOOTS);
        ItemStack food =  new ItemStack(Material.COOKED_BEEF);

        shulkerBox.getInventory().addItem(sword, helmet, chestplate, leggings, boots, food);
        meta.setBlockState(shulkerBox);
        shulker.setItemMeta(meta);
        player.getInventory().addItem(shulker);
    }
    void kitUHC(Player player) {
        ItemStack shulker = new ItemStack(Material.SHULKER_BOX);
        BlockStateMeta meta = (BlockStateMeta) shulker.getItemMeta();
        ShulkerBox shulkerBox = (ShulkerBox) meta.getBlockState();

        ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
        ItemStack axe = new ItemStack(Material.DIAMOND_AXE);
        ItemStack pickaxe = new ItemStack(Material.DIAMOND_PICKAXE);
        ItemStack bow = new ItemStack(Material.BOW);
        ItemStack crossbow = new ItemStack(Material.CROSSBOW);
        ItemStack helmet = new ItemStack(Material.DIAMOND_HELMET);
        ItemStack chestplate = new ItemStack(Material.DIAMOND_CHESTPLATE);
        ItemStack leggings = new ItemStack(Material.DIAMOND_LEGGINGS);
        ItemStack boots = new ItemStack(Material.DIAMOND_BOOTS);
        ItemStack shield = new ItemStack(Material.SHIELD);
        ItemStack apple =  new ItemStack(Material.GOLDEN_APPLE, 16);
        ItemStack water = new ItemStack(Material.WATER_BUCKET, 4);
        ItemStack lava = new ItemStack(Material.LAVA_BUCKET, 2);
        ItemStack cobble = new ItemStack(Material.COBBLESTONE, 128);
        ItemStack wood = new ItemStack(Material.OAK_WOOD, 128);
        ItemStack cobweb = new ItemStack(Material.COBWEB, 8);
        ItemStack arrow = new ItemStack(Material.ARROW, 16);

        sword.addEnchantment(Enchantment.SHARPNESS, 4);
        axe.addEnchantment(Enchantment.SHARPNESS, 1);
        pickaxe.addEnchantment(Enchantment.EFFICIENCY, 3);
        pickaxe.addEnchantment(Enchantment.UNBREAKING, 3);
        bow.addEnchantment(Enchantment.POWER, 1);
        crossbow.addEnchantment(Enchantment.PIERCING, 1);
        shield.addEnchantment(Enchantment.UNBREAKING, 3);

        helmet.addEnchantment(Enchantment.PROTECTION, 3);
        chestplate.addEnchantment(Enchantment.PROTECTION, 3);
        leggings.addEnchantment(Enchantment.PROTECTION, 2);
        boots.addEnchantment(Enchantment.PROTECTION, 3);

        shulkerBox.getInventory().addItem(sword, axe, pickaxe, helmet, chestplate, leggings, boots, apple, bow, crossbow, shield, water, lava, cobble, wood, cobweb, arrow);
        meta.setBlockState(shulkerBox);
        shulker.setItemMeta(meta);
        player.getInventory().addItem(shulker);
    }

}

