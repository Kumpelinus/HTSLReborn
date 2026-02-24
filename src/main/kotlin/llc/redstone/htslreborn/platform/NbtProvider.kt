package llc.redstone.htslreborn.platform

import java.nio.file.Path

interface NbtProvider {
    fun parseSnbt(snbt: String): Any
    fun readNbtFile(path: Path): Any
}

class NbtParseException(message: String, cause: Throwable? = null) : Exception(message, cause)
