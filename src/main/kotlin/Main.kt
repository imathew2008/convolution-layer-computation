import java.io.File

fun main() {
    val outDir = File("build/field-zone-debug")

    Rebuilt2026FieldZones.exportRawAndFilteredSvgs(
        folder = outDir,
        cellSizeIn = 1.0,
        pxPerInch = 2.0
    )

    println("Wrote:")
    println(File(outDir, "field_zones_raw.svg").absolutePath)
    println(File(outDir, "field_zones_filtered.svg").absolutePath)
}