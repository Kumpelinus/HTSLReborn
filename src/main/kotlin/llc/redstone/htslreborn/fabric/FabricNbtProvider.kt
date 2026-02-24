package llc.redstone.htslreborn.fabric

import llc.redstone.htslreborn.platform.NbtParseException
import llc.redstone.htslreborn.platform.NbtProvider
import net.minecraft.nbt.NbtCompound
import net.minecraft.nbt.NbtIo
import net.minecraft.nbt.StringNbtReader
import java.io.DataInputStream
import java.nio.file.Path
import kotlin.io.path.inputStream
import kotlin.io.path.name

object FabricNbtProvider : NbtProvider {
    override fun parseSnbt(snbt: String): NbtCompound {
        try {
            return StringNbtReader.readCompound(snbt)
        } catch (e: Exception) {
            throw NbtParseException("Failed to parse SNBT string", e)
        }
    }

    override fun readNbtFile(path: Path): NbtCompound {
        val name = path.name
        if (name.endsWith(".nbt")) {
            try {
                val dataInputStream = DataInputStream(path.inputStream())
                return NbtIo.readCompound(dataInputStream).also {
                    dataInputStream.close()
                }
            } catch (e: Exception) {
                throw NbtParseException("Failed to read NBT file: $name", e)
            }
        }
        throw NbtParseException("Unsupported file extension for NBT conversion: $name")
    }
}
