package com.polemica.menuBaneos.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class MenuListener implements Listener {

    @EventHandler
    public void alHacerClic(InventoryClickEvent event) {

        String titulo = event.getView().getTitle();

        // Verificamos si es nuestro menú para no cancelar clics en cofres normales
        if (!titulo.startsWith("Guaropolis | Castigar: ")) {
            return;
        }

        // SEGURIDAD: Cancelamos el clic para que no se lleven el ítem
        event.setCancelled(true);

        if (event.getCurrentItem() == null) return;

        Material clickeado = event.getCurrentItem().getType();
        Player staff = (Player) event.getWhoClicked();

        // Extraemos el nombre del jugador del título
        String objetivo = titulo.replace("Guaropolis | Castigar: ", "");

        // martillazo :D
        staff.playSound(staff.getLocation(), org.bukkit.Sound.BLOCK_ANVIL_LAND, 1, 1);

        // Cerramos el menú
        staff.closeInventory();

        //  SWITCH CON TODOS LOS BOTONES
        switch (clickeado) {
            case DIAMOND_SWORD:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "ban " + objetivo + " Uso de Cheats/Hacks");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apermanentemente.");
                break;

            case DIAMOND_ORE:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 14d Uso de X-Ray");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apor 14 Días.");
                break;

            case COBWEB:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 14d Explotar Bugs");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apor 14 Días.");
                break;

            case COMMAND_BLOCK:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "ban " + objetivo + " Abuso de Comandos");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apermanentemente.");
                break;

            case NAME_TAG:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "ban " + objetivo + " Suplantar Staff");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apermanentemente.");
                break;

            case PLAYER_HEAD:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "ban-ip " + objetivo + " Multicuentas");
                staff.sendMessage("§aHas baneado por IP a §e" + objetivo + " §apor 14 Días.");
                break;

            case PAPER:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 7d Spam / Autopromoción");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apor 7 Días.");
                break;

            case ENDER_PEARL:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 7d TP Kill");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apor 7 Días.");
                break;

            case RED_BED:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 3d Desconexión en Combate");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apor 3 Días.");
                break;

            case OBSIDIAN:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 3d Abuso de ProtectionStone");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §apor 3 Días.");
                break;

            case GOLD_INGOT:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + objetivo + " 3d Matar Arreglado (Dinero)");
                staff.sendMessage("§aHas baneado a §e" + objetivo + " §ay se notificó el reset de dinero.");
                break;

            case ROTTEN_FLESH:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "warn " + objetivo + " Conducta Tóxica / Acoso");
                staff.sendMessage("§eHas enviado una advertencia a §6" + objetivo);
                break;
            case WHEAT:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "warn " + objetivo + " Granjas masivas / Lag");
                staff.sendMessage("§eHas enviado una advertencia a §6" + objetivo + " §epor Granjas/Lag.");
                break;

            case REPEATER:
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "warn " + objetivo + " Uso de Chunkloaders");
                staff.sendMessage("§eHas enviado una advertencia a §6" + objetivo + " §epor Chunkloaders.");
                break;

            case WRITABLE_BOOK:
                // Como esta regla dice "dependiendo del nivel", mandamos un aviso para que el Staff decida
                staff.sendMessage("§c§lINFO §8» §fPara acoso/amenazas usa el comando manual según el nivel.");
                staff.sendMessage("§7Ej: /tempban " + objetivo + " 2d Acoso nivel 1");
                break;

            default:
                staff.sendMessage("§cEste botón aún no tiene un comando asignado.");
                break;
        }
    }
}
