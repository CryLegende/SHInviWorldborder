package org.Cry_Legende.sHInviWorldborder;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * Messages du chat, lus dans messages.yml. Un message vide n'est pas envoyé.
 */
final class Messages {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacyAmpersand();

    private final YamlConfiguration file;

    Messages(YamlConfiguration file) {
        this.file = file;
    }

    /** Texte brut de « key » (codes & non appliqués) ; une clé absente du fichier prend le texte du jar. */
    String text(String key) {
        String text = file.getString(key);
        return text == null ? "" : text;
    }

    /** Envoie le message « key », chaque paire de « replacements » remplaçant {nom} par sa valeur. */
    void send(CommandSender to, String key, String... replacements) {
        String text = text(key);
        if (text.isEmpty()) {
            return;
        }
        for (int i = 0; i + 1 < replacements.length; i += 2) {
            text = text.replace("{" + replacements[i] + "}", replacements[i + 1]);
        }
        to.sendMessage(LEGACY.deserialize(text));
    }
}
