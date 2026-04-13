package com.polemica.menuBaneos.commands;
import com.polemica.menuBaneos.menus.MenuCastigo;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ComandoCastigar implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        // Verificar que es un jugador
        if (!(sender instanceof Player)){
            sender.sendMessage("Este comando es solo para jugadores.");
            return  true;
        }
        // Trasformar el sender a player para metodos de jugador
        Player staff = (Player) sender;
        // Seguridad
        if (!staff.hasPermission("polemica.staff")){
            staff.sendMessage("§cNo tienes permiso para hacer esto.");
            return true;
        }
        //logica: verifica que haya escrito el nick del user a castigar
        if (args.length == 0){
            staff.sendMessage("§cUso correcto: /castigar <jugador>");
            return true;

        }
        String objetivo = args[0]; // guarda el nick del user q escribieron

        //Accion
        staff.sendMessage("§aAbriendo menu de castigo para: §e" + objetivo);
        MenuCastigo menu = new MenuCastigo();
        menu.abrirMenu(staff, objetivo);
        return true;
    }
}
