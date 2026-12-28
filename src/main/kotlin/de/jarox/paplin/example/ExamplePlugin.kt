package de.jarox.paplin.example

import de.jarox.paplin.PaplinPlugin
import de.jarox.paplin.chat.component
import de.jarox.paplin.chat.mini
import de.jarox.paplin.chat.showTitle
import de.jarox.paplin.data.dataKey
import de.jarox.paplin.data.get
import de.jarox.paplin.data.set
import de.jarox.paplin.event.listen
import de.jarox.paplin.gui.gui
import de.jarox.paplin.item.item
import de.jarox.paplin.scheduler.runSync
import dev.jorel.commandapi.kotlindsl.anyExecutor
import dev.jorel.commandapi.kotlindsl.commandTree
import dev.jorel.commandapi.kotlindsl.greedyStringArgument
import dev.jorel.commandapi.kotlindsl.playerExecutor
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Material
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.player.PlayerJoinEvent
import kotlin.time.Duration.Companion.seconds

class ExamplePlugin : PaplinPlugin() {
    override fun enable() {
        // a command with an optional text: /mycommand, /mycommand Hello
        commandTree("mycommand") {
            anyExecutor { sender, _ ->
                sender.sendMessage(component("Hello, world!") { color = NamedTextColor.GREEN })
            }

            greedyStringArgument("message") {
                anyExecutor { sender, args ->
                    sender.sendMessage(component(args["message"] as String))
                }
            }
        }

        // a menu with buttons: /menu
        val menu =
            gui(component("Example menu"), rows = 3) {
                button(row = 2, column = 4, item(Material.GRASS_BLOCK) { name("Spawn") }) {
                    player.teleport(player.world.spawnLocation)
                    player.closeInventory()
                }
                button(row = 2, column = 6, item(Material.GOLDEN_APPLE) { name("Heal") }) {
                    player.health = 20.0
                    player.closeInventory()
                }
                fill(item(Material.GRAY_STAINED_GLASS_PANE) { name(" ") })
            }
        commandTree("menu") {
            playerExecutor { player, _ -> menu.open(player) }
        }

        // count broken blocks, saved with the player
        val brokenBlocks = dataKey<Int>("broken_blocks")
        listen<BlockBreakEvent>(ignoreCancelled = true) {
            val count = (it.player[brokenBlocks] ?: 0) + 1
            it.player[brokenBlocks] = count
            it.player.sendActionBar(mini("<gray>Blocks broken: <gold><count>", "count" to count))
        }

        // greet joining players one second later
        listen<PlayerJoinEvent> {
            val player = it.player
            runSync(delay = 1.seconds) { player.showTitle(component("Welcome, ${player.name}!")) }
        }
    }
}
