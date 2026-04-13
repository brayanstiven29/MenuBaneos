package com.polemica.menuBaneos.menus;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.checkerframework.common.value.qual.ArrayLenRange;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

public class MenuCastigo {
    public void abrirMenu(Player staff, String objetivo) {
        Inventory gui = Bukkit.createInventory(null, 54, "Guaropolis | Castigar: " + objetivo);

        // Fila 1: infracciones graves y hacks
        gui.setItem(10, crearBoton(Material.DIAMOND_SWORD, "§4§lCheats/Hacks", "§7Castigo: §cBan Permanente", "§7Uso de clientes modificados."));
        gui.setItem(11, crearBoton(Material.DIAMOND_ORE, "§c§lUso de X-Ray", "§7Castigo: §cBan 14 Días"));
        gui.setItem(12, crearBoton(Material.COBWEB, "§c§lExplotar Bugs", "§7Castigo: §cBan 14 Días", "§7Beneficio propio con errores del juego."));
        gui.setItem(13, crearBoton(Material.COMMAND_BLOCK, "§4§lAbuso de Comandos", "§7Castigo: §cBan Permanente"));
        gui.setItem(14, crearBoton(Material.NAME_TAG, "§4§lSuplantar Staff", "§7Castigo: §cBan Permanente"));
        gui.setItem(15, crearBoton(Material.PLAYER_HEAD, "§c§lMulticuentas", "§7Castigo: §cBan IP 14 Días"));

        // FILA 2: JUGABILIDAD Y CHAT
        gui.setItem(19, crearBoton(Material.PAPER, "§e§lSpam / Autopromoción", "§7Castigo: §eBan 7 Días"));
        gui.setItem(20, crearBoton(Material.ENDER_PEARL, "§e§lTP Kill", "§7Castigo: §eBan 7 Días"));
        gui.setItem(21, crearBoton(Material.RED_BED, "§e§lDesconexión en Combate", "§7Castigo: §eBan 3 Días", "§7Desconectarse para evitar morir."));
        gui.setItem(22, crearBoton(Material.OBSIDIAN, "§e§lAbuso de ProtectionStone", "§7Castigo: §eBan 3 Días"));
        gui.setItem(23, crearBoton(Material.GOLD_INGOT, "§e§lMatar Arreglado (Dinero)", "§7Castigo: §eBan 3 Días + Reset Dinero"));
        gui.setItem(24, crearBoton(Material.ROTTEN_FLESH, "§e§lConducta Tóxica / Acoso", "§7Castigo: §eSanción variable"));

        // FILA 3: REGLAS ADICIONALES
        gui.setItem(28, crearBoton(Material.WHEAT, "§6§lGranjas masivas / Lag", "§7Castigo: §eAviso / Eliminación"));
        gui.setItem(29, crearBoton(Material.REPEATER, "§6§lChunkloaders", "§7Castigo: §eDestrucción y Aviso"));
        gui.setItem(30, crearBoton(Material.WRITABLE_BOOK, "§c§lAcoso / Amenazas", "§7Castigo: §cSanción Variable"));

        //mi firma

        gui.setItem(53, crearBoton(Material.NETHER_STAR, "§b§lAutor del Plugin", "§7Desarrollado por: §fDereek", "§7Versión: §a1.0"));

        // Abrirle el menú al Staff
        staff.openInventory(gui);
    }


    private ItemStack crearBoton(Material material, String nombre, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(nombre);
            meta.setLore(java.util.Arrays.asList(lore));
            item.setItemMeta(meta);
        }
        return item;
    }
}