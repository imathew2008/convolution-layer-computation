import java.io.File
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

object Rebuilt2026FieldZones {
    // =========================
    // Zone ids
    // =========================
    const val UNKNOWN = 0

    const val BLUE_ZONE = 1
    const val NEUTRAL_ZONE = 2
    const val RED_ZONE = 3

    const val BLUE_HUB_LEFT = 10
    const val BLUE_HUB_CENTER = 11
    const val BLUE_HUB_RIGHT = 12

    const val RED_HUB_LEFT = 13
    const val RED_HUB_CENTER = 14
    const val RED_HUB_RIGHT = 15

    const val BLUE_TRENCH_LEFT = 20
    const val BLUE_TRENCH_CENTER = 21
    const val BLUE_TRENCH_RIGHT = 22

    const val RED_TRENCH_LEFT = 23
    const val RED_TRENCH_CENTER = 24
    const val RED_TRENCH_RIGHT = 25

    const val BLUE_BUMP_TOP_LEFT = 30
    const val BLUE_BUMP_TOP_CENTER = 31
    const val BLUE_BUMP_TOP_RIGHT = 32

    const val BLUE_BUMP_BOTTOM_LEFT = 33
    const val BLUE_BUMP_BOTTOM_CENTER = 34
    const val BLUE_BUMP_BOTTOM_RIGHT = 35

    const val RED_BUMP_TOP_LEFT = 36
    const val RED_BUMP_TOP_CENTER = 37
    const val RED_BUMP_TOP_RIGHT = 38

    const val RED_BUMP_BOTTOM_LEFT = 39
    const val RED_BUMP_BOTTOM_CENTER = 40
    const val RED_BUMP_BOTTOM_RIGHT = 41

    const val BLUE_OUTPOST = 50
    const val RED_OUTPOST = 51

    const val BLUE_TOWER = 60
    const val RED_TOWER = 61

    const val BLUE_DEPOT = 70
    const val RED_DEPOT = 71

    // =========================
    // Field dimensions (welded perimeter)
    // Sheet 3
    // =========================
    const val FIELD_WIDTH_IN = 651.22
    const val FIELD_HEIGHT_IN = 317.69
    const val FIELD_CENTER_X = 325.61
    const val FIELD_CENTER_Y = 158.84

    // =========================
    // Grid resolution
    // =========================
    const val CELL_SIZE_IN = 1.0

    // =========================
    // Background semantic zones
    // Tunable design choice
    // =========================
    const val BLUE_NEUTRAL_X = 217.0
    const val NEUTRAL_RED_X = 434.0

    // =========================
    // Hub dimensions
    // Sheet 4 references 58.41 and 120.36
    // AprilTag centers from sheet 11
    // =========================
    const val HUB_CENTER_WIDTH = 58.41
    const val HUB_TOTAL_HEIGHT = 120.36
    const val HUB_SIDE_BAND = 18.0

    const val BLUE_HUB_CENTER_X = 182.11
    const val BLUE_HUB_CENTER_Y = 158.84

    const val RED_HUB_CENTER_X = 469.11
    const val RED_HUB_CENTER_Y = 158.84

    // =========================
    // Trench dimensions
    // Sheet 8 controlled dimensions: 50.34 and 73.00
    // Use vertical 3-band objects
    // AprilTag X locations from sheet 11 averaged per trench
    // =========================
    const val TRENCH_CENTER_WIDTH = 50.34
    const val TRENCH_TOTAL_HEIGHT = 73.00
    const val TRENCH_SIDE_BAND = 12.0

    const val BLUE_TRENCH_X = (183.59 + 180.64) / 2.0
    const val RED_TRENCH_X = (467.64 + 470.59) / 2.0

    const val TRENCH_TOP_Y = 25.37
    const val TRENCH_BOTTOM_Y = 292.31

    // =========================
    // Bump dimensions
    // Sheet 3 references 47.00 and 44.40
    // There are 4 total bumps from sheet 2
    // Bump placement is a tunable map choice
    // =========================
    const val BUMP_CENTER_WIDTH = 47.00
    const val BUMP_TOTAL_HEIGHT = 44.40
    const val BUMP_SIDE_BAND = 12.0

    // Put bumps in the same vertical stack as trench/hub
    const val BLUE_BUMP_X = BLUE_TRENCH_X
    const val RED_BUMP_X = RED_TRENCH_X

    // Use actual edges, not centers
    const val HUB_TOP_EDGE = BLUE_HUB_CENTER_Y - HUB_TOTAL_HEIGHT / 2.0
    const val HUB_BOTTOM_EDGE = BLUE_HUB_CENTER_Y + HUB_TOTAL_HEIGHT / 2.0

    const val TOP_TRENCH_BOTTOM_EDGE = TRENCH_TOP_Y + TRENCH_TOTAL_HEIGHT / 2.0
    const val BOTTOM_TRENCH_TOP_EDGE = TRENCH_BOTTOM_Y - TRENCH_TOTAL_HEIGHT / 2.0

    // Center each bump in the gap
    const val BLUE_BUMP_TOP_Y = (TOP_TRENCH_BOTTOM_EDGE + HUB_TOP_EDGE) / 2.0
    const val BLUE_BUMP_BOTTOM_Y = (HUB_BOTTOM_EDGE + BOTTOM_TRENCH_TOP_EDGE) / 2.0

    const val RED_BUMP_TOP_Y = BLUE_BUMP_TOP_Y
    const val RED_BUMP_BOTTOM_Y = BLUE_BUMP_BOTTOM_Y

    // =========================
    // Outposts
    // Sheet 11 coordinates place blue at low-left and red at high-right
    // =========================
    const val OUTPOST_WIDTH_X = 32.0
    const val OUTPOST_HEIGHT_Y = 28.13

    const val BLUE_OUTPOST_CENTER_X = OUTPOST_WIDTH_X / 2.0
    const val BLUE_OUTPOST_CENTER_Y = OUTPOST_HEIGHT_Y / 2.0

    const val RED_OUTPOST_CENTER_X = FIELD_WIDTH_IN - OUTPOST_WIDTH_X / 2.0
    const val RED_OUTPOST_CENTER_Y = FIELD_HEIGHT_IN - OUTPOST_HEIGHT_Y / 2.0

    // =========================
    // Towers
    // Exact footprint not clearly established from the pages inspected,
    // so keep these tunable placeholders anchored near tag positions.
    // =========================
    const val TOWER_WIDTH_X = 24.0
    const val TOWER_HEIGHT_Y = 36.0

    const val BLUE_TOWER_CENTER_X = 12.0
    const val BLUE_TOWER_CENTER_Y = (147.47 + 164.47) / 2.0

    const val RED_TOWER_CENTER_X = FIELD_WIDTH_IN - 12.0
    const val RED_TOWER_CENTER_Y = (153.22 + 170.22) / 2.0

    // =========================
    // Depots
    // Tunable placeholders
    // =========================
    const val DEPOT_WIDTH_X = 36.0
    const val DEPOT_HEIGHT_Y = 36.0

    // Flush to alliance wall, offset from corner like the drawing
    const val BLUE_DEPOT_CENTER_X = DEPOT_WIDTH_X / 2.0
    const val BLUE_DEPOT_CENTER_Y = FIELD_HEIGHT_IN - 49.84

    const val RED_DEPOT_CENTER_X = FIELD_WIDTH_IN - DEPOT_WIDTH_X / 2.0
    const val RED_DEPOT_CENTER_Y = 49.84

    data class IntGrid(
        val width: Int,
        val height: Int,
        val cellSizeIn: Double,
        val data: IntArray = IntArray(width * height)
    ) {
        fun index(x: Int, y: Int): Int = y * width + x

        fun get(x: Int, y: Int): Int = data[index(x, y)]

        fun set(x: Int, y: Int, value: Int) {
            data[index(x, y)] = value
        }

        fun worldX(cellX: Int): Double = (cellX + 0.5) * cellSizeIn
        fun worldY(cellY: Int): Double = (cellY + 0.5) * cellSizeIn

        fun cellX(worldX: Double): Int =
            (worldX / cellSizeIn).toInt().coerceIn(0, width - 1)

        fun cellY(worldY: Double): Int =
            (worldY / cellSizeIn).toInt().coerceIn(0, height - 1)
    }

    data class Rect(
        val minX: Double,
        val minY: Double,
        val maxX: Double,
        val maxY: Double
    ) {
        fun contains(x: Double, y: Double): Boolean {
            return x in minX..maxX && y in minY..maxY
        }
    }

    // =========================
    // Public API
    // =========================
    fun buildRawFieldGrid(cellSizeIn: Double = CELL_SIZE_IN): IntGrid {
        val width = (FIELD_WIDTH_IN / cellSizeIn).roundToInt()
        val height = (FIELD_HEIGHT_IN / cellSizeIn).roundToInt()
        val grid = IntGrid(width, height, cellSizeIn)

        paintBaseZones(grid)
        paintHubs(grid)
        paintTrenches(grid)
        paintBumps(grid)
        paintOutposts(grid)
        paintTowers(grid)
        paintDepots(grid)

        return grid
    }

    /**
     * 5x5 strict uniform kernel:
     * if all 25 cells are the same label -> keep that label
     * else -> UNKNOWN
     */
    fun uniformKernelCircle(input: IntGrid, radius: Int = 6): IntGrid {

        val output = IntGrid(input.width, input.height, input.cellSizeIn)

        val r2 = radius * radius

        for (y in 0 until input.height) {
            for (x in 0 until input.width) {

                val base = input.get(x, y)
                var same = true

                for (dy in -radius..radius) {
                    for (dx in -radius..radius) {

                        // Skip cells outside the circle
                        if (dx*dx + dy*dy > r2) continue

                        val sx = (x + dx).coerceIn(0, input.width - 1)
                        val sy = (y + dy).coerceIn(0, input.height - 1)

                        if (input.get(sx, sy) != base) {
                            same = false
                            break
                        }
                    }
                    if (!same) break
                }

                output.set(x, y, if (same) base else UNKNOWN)
            }
        }

        return output
    }

    fun zoneAt(grid: IntGrid, xIn: Double, yIn: Double): Int {
        return grid.get(grid.cellX(xIn), grid.cellY(yIn))
    }

    fun zoneName(id: Int): String = when (id) {
        UNKNOWN -> "UNKNOWN"

        BLUE_ZONE -> "BLUE_ZONE"
        NEUTRAL_ZONE -> "NEUTRAL_ZONE"
        RED_ZONE -> "RED_ZONE"

        BLUE_HUB_LEFT -> "BLUE_HUB_LEFT"
        BLUE_HUB_CENTER -> "BLUE_HUB_CENTER"
        BLUE_HUB_RIGHT -> "BLUE_HUB_RIGHT"

        RED_HUB_LEFT -> "RED_HUB_LEFT"
        RED_HUB_CENTER -> "RED_HUB_CENTER"
        RED_HUB_RIGHT -> "RED_HUB_RIGHT"

        BLUE_TRENCH_LEFT -> "BLUE_TRENCH_LEFT"
        BLUE_TRENCH_CENTER -> "BLUE_TRENCH_CENTER"
        BLUE_TRENCH_RIGHT -> "BLUE_TRENCH_RIGHT"

        RED_TRENCH_LEFT -> "RED_TRENCH_LEFT"
        RED_TRENCH_CENTER -> "RED_TRENCH_CENTER"
        RED_TRENCH_RIGHT -> "RED_TRENCH_RIGHT"

        BLUE_BUMP_TOP_LEFT -> "BLUE_BUMP_TOP_LEFT"
        BLUE_BUMP_TOP_CENTER -> "BLUE_BUMP_TOP_CENTER"
        BLUE_BUMP_TOP_RIGHT -> "BLUE_BUMP_TOP_RIGHT"

        BLUE_BUMP_BOTTOM_LEFT -> "BLUE_BUMP_BOTTOM_LEFT"
        BLUE_BUMP_BOTTOM_CENTER -> "BLUE_BUMP_BOTTOM_CENTER"
        BLUE_BUMP_BOTTOM_RIGHT -> "BLUE_BUMP_BOTTOM_RIGHT"

        RED_BUMP_TOP_LEFT -> "RED_BUMP_TOP_LEFT"
        RED_BUMP_TOP_CENTER -> "RED_BUMP_TOP_CENTER"
        RED_BUMP_TOP_RIGHT -> "RED_BUMP_TOP_RIGHT"

        RED_BUMP_BOTTOM_LEFT -> "RED_BUMP_BOTTOM_LEFT"
        RED_BUMP_BOTTOM_CENTER -> "RED_BUMP_BOTTOM_CENTER"
        RED_BUMP_BOTTOM_RIGHT -> "RED_BUMP_BOTTOM_RIGHT"

        BLUE_OUTPOST -> "BLUE_OUTPOST"
        RED_OUTPOST -> "RED_OUTPOST"

        BLUE_TOWER -> "BLUE_TOWER"
        RED_TOWER -> "RED_TOWER"

        BLUE_DEPOT -> "BLUE_DEPOT"
        RED_DEPOT -> "RED_DEPOT"

        else -> "ZONE_$id"
    }

    fun zoneColor(id: Int): String = when (id) {
        UNKNOWN -> "#000000"

        BLUE_ZONE -> "#2f6fff"
        NEUTRAL_ZONE -> "#909090"
        RED_ZONE -> "#ff4a4a"

        BLUE_HUB_LEFT -> "#93b7ff"
        BLUE_HUB_CENTER -> "#3c8dff"
        BLUE_HUB_RIGHT -> "#1d4ed8"

        RED_HUB_LEFT -> "#fca5a5"
        RED_HUB_CENTER -> "#ef4444"
        RED_HUB_RIGHT -> "#b91c1c"

        BLUE_TRENCH_LEFT -> "#bcd3ff"
        BLUE_TRENCH_CENTER -> "#60a5fa"
        BLUE_TRENCH_RIGHT -> "#2563eb"

        RED_TRENCH_LEFT -> "#fecaca"
        RED_TRENCH_CENTER -> "#f87171"
        RED_TRENCH_RIGHT -> "#dc2626"

        BLUE_BUMP_TOP_LEFT -> "#c7d2fe"
        BLUE_BUMP_TOP_CENTER -> "#818cf8"
        BLUE_BUMP_TOP_RIGHT -> "#4f46e5"

        BLUE_BUMP_BOTTOM_LEFT -> "#a5b4fc"
        BLUE_BUMP_BOTTOM_CENTER -> "#6366f1"
        BLUE_BUMP_BOTTOM_RIGHT -> "#4338ca"

        RED_BUMP_TOP_LEFT -> "#fbcfe8"
        RED_BUMP_TOP_CENTER -> "#ec4899"
        RED_BUMP_TOP_RIGHT -> "#be185d"

        RED_BUMP_BOTTOM_LEFT -> "#f9a8d4"
        RED_BUMP_BOTTOM_CENTER -> "#db2777"
        RED_BUMP_BOTTOM_RIGHT -> "#9d174d"

        BLUE_OUTPOST -> "#06b6d4"
        RED_OUTPOST -> "#f97316"

        BLUE_TOWER -> "#14b8a6"
        RED_TOWER -> "#fb7185"

        BLUE_DEPOT -> "#22c55e"
        RED_DEPOT -> "#eab308"

        else -> "#ffffff"
    }

    fun exportGridSvg(
        grid: IntGrid,
        outFile: File,
        pxPerInch: Double = 2.0,
        drawGridLines: Boolean = false,
        title: String = "Field Zone Grid"
    ) {
        val svgWidth = FIELD_WIDTH_IN * pxPerInch
        val svgHeight = FIELD_HEIGHT_IN * pxPerInch
        val cellPx = grid.cellSizeIn * pxPerInch

        val sb = StringBuilder()
        sb.appendLine("""<?xml version="1.0" encoding="UTF-8"?>""")
        sb.appendLine(
            """<svg xmlns="http://www.w3.org/2000/svg" width="$svgWidth" height="$svgHeight" viewBox="0 0 $svgWidth $svgHeight">"""
        )
        sb.appendLine("""  <title>${escapeXml(title)}</title>""")
        sb.appendLine("""  <rect x="0" y="0" width="$svgWidth" height="$svgHeight" fill="#111111"/>""")

        for (y in 0 until grid.height) {
            for (x in 0 until grid.width) {
                val fill = zoneColor(grid.get(x, y))
                val px = x * cellPx
                val py = y * cellPx

                if (drawGridLines) {
                    sb.appendLine(
                        """  <rect x="$px" y="$py" width="$cellPx" height="$cellPx" fill="$fill" stroke="#00000022" stroke-width="0.25"/>"""
                    )
                } else {
                    sb.appendLine(
                        """  <rect x="$px" y="$py" width="$cellPx" height="$cellPx" fill="$fill"/>"""
                    )
                }
            }
        }

        sb.appendLine("""</svg>""")
        outFile.writeText(sb.toString())
    }

    fun exportRawAndFilteredSvgs(
        folder: File,
        cellSizeIn: Double = CELL_SIZE_IN,
        pxPerInch: Double = 2.0
    ) {
        if (!folder.exists()) folder.mkdirs()

        val raw = buildRawFieldGrid(cellSizeIn)
        val filtered = uniformKernelCircle(raw, radius = 3)

        exportGridSvg(
            grid = raw,
            outFile = File(folder, "field_zones_raw.svg"),
            pxPerInch = pxPerInch,
            drawGridLines = false,
            title = "Raw Field Zone Grid"
        )

        exportGridSvg(
            grid = filtered,
            outFile = File(folder, "field_zones_filtered.svg"),
            pxPerInch = pxPerInch,
            drawGridLines = false,
            title = "Filtered Field Zone Grid"
        )
    }

    // =========================
    // Painting
    // =========================
    private fun paintBaseZones(grid: IntGrid) {
        for (y in 0 until grid.height) {
            for (x in 0 until grid.width) {
                val wx = grid.worldX(x)
                val zone = when {
                    wx < BLUE_NEUTRAL_X -> BLUE_ZONE
                    wx < NEUTRAL_RED_X -> NEUTRAL_ZONE
                    else -> RED_ZONE
                }
                grid.set(x, y, zone)
            }
        }
    }

    private fun paintHubs(grid: IntGrid) {
        paintThreeBandVertical(
            grid = grid,
            centerX = BLUE_HUB_CENTER_X,
            centerY = BLUE_HUB_CENTER_Y,
            centerWidth = HUB_CENTER_WIDTH,
            totalHeight = HUB_TOTAL_HEIGHT,
            sideBandWidth = HUB_SIDE_BAND,
            leftZone = BLUE_HUB_LEFT,
            centerZone = BLUE_HUB_CENTER,
            rightZone = BLUE_HUB_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = RED_HUB_CENTER_X,
            centerY = RED_HUB_CENTER_Y,
            centerWidth = HUB_CENTER_WIDTH,
            totalHeight = HUB_TOTAL_HEIGHT,
            sideBandWidth = HUB_SIDE_BAND,
            leftZone = RED_HUB_LEFT,
            centerZone = RED_HUB_CENTER,
            rightZone = RED_HUB_RIGHT
        )
    }

    private fun paintTrenches(grid: IntGrid) {
        paintThreeBandVertical(
            grid = grid,
            centerX = BLUE_TRENCH_X,
            centerY = TRENCH_TOP_Y,
            centerWidth = TRENCH_CENTER_WIDTH,
            totalHeight = TRENCH_TOTAL_HEIGHT,
            sideBandWidth = TRENCH_SIDE_BAND,
            leftZone = BLUE_TRENCH_LEFT,
            centerZone = BLUE_TRENCH_CENTER,
            rightZone = BLUE_TRENCH_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = BLUE_TRENCH_X,
            centerY = TRENCH_BOTTOM_Y,
            centerWidth = TRENCH_CENTER_WIDTH,
            totalHeight = TRENCH_TOTAL_HEIGHT,
            sideBandWidth = TRENCH_SIDE_BAND,
            leftZone = BLUE_TRENCH_LEFT,
            centerZone = BLUE_TRENCH_CENTER,
            rightZone = BLUE_TRENCH_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = RED_TRENCH_X,
            centerY = TRENCH_TOP_Y,
            centerWidth = TRENCH_CENTER_WIDTH,
            totalHeight = TRENCH_TOTAL_HEIGHT,
            sideBandWidth = TRENCH_SIDE_BAND,
            leftZone = RED_TRENCH_LEFT,
            centerZone = RED_TRENCH_CENTER,
            rightZone = RED_TRENCH_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = RED_TRENCH_X,
            centerY = TRENCH_BOTTOM_Y,
            centerWidth = TRENCH_CENTER_WIDTH,
            totalHeight = TRENCH_TOTAL_HEIGHT,
            sideBandWidth = TRENCH_SIDE_BAND,
            leftZone = RED_TRENCH_LEFT,
            centerZone = RED_TRENCH_CENTER,
            rightZone = RED_TRENCH_RIGHT
        )
    }

    private fun paintBumps(grid: IntGrid) {
        paintThreeBandVertical(
            grid = grid,
            centerX = BLUE_BUMP_X,
            centerY = BLUE_BUMP_TOP_Y,
            centerWidth = BUMP_CENTER_WIDTH,
            totalHeight = BUMP_TOTAL_HEIGHT,
            sideBandWidth = BUMP_SIDE_BAND,
            leftZone = BLUE_BUMP_TOP_LEFT,
            centerZone = BLUE_BUMP_TOP_CENTER,
            rightZone = BLUE_BUMP_TOP_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = BLUE_BUMP_X,
            centerY = BLUE_BUMP_BOTTOM_Y,
            centerWidth = BUMP_CENTER_WIDTH,
            totalHeight = BUMP_TOTAL_HEIGHT,
            sideBandWidth = BUMP_SIDE_BAND,
            leftZone = BLUE_BUMP_BOTTOM_LEFT,
            centerZone = BLUE_BUMP_BOTTOM_CENTER,
            rightZone = BLUE_BUMP_BOTTOM_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = RED_BUMP_X,
            centerY = RED_BUMP_TOP_Y,
            centerWidth = BUMP_CENTER_WIDTH,
            totalHeight = BUMP_TOTAL_HEIGHT,
            sideBandWidth = BUMP_SIDE_BAND,
            leftZone = RED_BUMP_TOP_LEFT,
            centerZone = RED_BUMP_TOP_CENTER,
            rightZone = RED_BUMP_TOP_RIGHT
        )

        paintThreeBandVertical(
            grid = grid,
            centerX = RED_BUMP_X,
            centerY = RED_BUMP_BOTTOM_Y,
            centerWidth = BUMP_CENTER_WIDTH,
            totalHeight = BUMP_TOTAL_HEIGHT,
            sideBandWidth = BUMP_SIDE_BAND,
            leftZone = RED_BUMP_BOTTOM_LEFT,
            centerZone = RED_BUMP_BOTTOM_CENTER,
            rightZone = RED_BUMP_BOTTOM_RIGHT
        )
    }

    private fun paintOutposts(grid: IntGrid) {
        paintRect(
            grid,
            centeredRect(
                BLUE_OUTPOST_CENTER_X,
                BLUE_OUTPOST_CENTER_Y,
                OUTPOST_WIDTH_X,
                OUTPOST_HEIGHT_Y
            ),
            BLUE_OUTPOST
        )

        paintRect(
            grid,
            centeredRect(
                RED_OUTPOST_CENTER_X,
                RED_OUTPOST_CENTER_Y,
                OUTPOST_WIDTH_X,
                OUTPOST_HEIGHT_Y
            ),
            RED_OUTPOST
        )
    }

    private fun paintTowers(grid: IntGrid) {
        paintRect(
            grid,
            centeredRect(
                BLUE_TOWER_CENTER_X,
                BLUE_TOWER_CENTER_Y,
                TOWER_WIDTH_X,
                TOWER_HEIGHT_Y
            ),
            BLUE_TOWER
        )

        paintRect(
            grid,
            centeredRect(
                RED_TOWER_CENTER_X,
                RED_TOWER_CENTER_Y,
                TOWER_WIDTH_X,
                TOWER_HEIGHT_Y
            ),
            RED_TOWER
        )
    }

    private fun paintDepots(grid: IntGrid) {
        paintRect(
            grid,
            centeredRect(
                BLUE_DEPOT_CENTER_X,
                BLUE_DEPOT_CENTER_Y,
                DEPOT_WIDTH_X,
                DEPOT_HEIGHT_Y
            ),
            BLUE_DEPOT
        )

        paintRect(
            grid,
            centeredRect(
                RED_DEPOT_CENTER_X,
                RED_DEPOT_CENTER_Y,
                DEPOT_WIDTH_X,
                DEPOT_HEIGHT_Y
            ),
            RED_DEPOT
        )
    }

    private fun paintRect(grid: IntGrid, rect: Rect, zone: Int) {
        val minCellX = max(0, (rect.minX / grid.cellSizeIn).toInt())
        val maxCellX = min(grid.width - 1, (rect.maxX / grid.cellSizeIn).toInt())
        val minCellY = max(0, (rect.minY / grid.cellSizeIn).toInt())
        val maxCellY = min(grid.height - 1, (rect.maxY / grid.cellSizeIn).toInt())

        for (y in minCellY..maxCellY) {
            for (x in minCellX..maxCellX) {
                val wx = grid.worldX(x)
                val wy = grid.worldY(y)
                if (rect.contains(wx, wy)) {
                    grid.set(x, y, zone)
                }
            }
        }
    }

    /**
     * Vertical 3-band object:
     * [left band][center][right band]
     */
    private fun paintThreeBandVertical(
        grid: IntGrid,
        centerX: Double,
        centerY: Double,
        centerWidth: Double,
        totalHeight: Double,
        sideBandWidth: Double,
        leftZone: Int,
        centerZone: Int,
        rightZone: Int
    ) {
        val y0 = centerY - totalHeight / 2.0
        val y1 = centerY + totalHeight / 2.0

        val centerMinX = centerX - centerWidth / 2.0
        val centerMaxX = centerX + centerWidth / 2.0

        paintRect(grid, Rect(centerMinX - sideBandWidth, y0, centerMinX, y1), leftZone)
        paintRect(grid, Rect(centerMinX, y0, centerMaxX, y1), centerZone)
        paintRect(grid, Rect(centerMaxX, y0, centerMaxX + sideBandWidth, y1), rightZone)
    }

    private fun centeredRect(
        centerX: Double,
        centerY: Double,
        width: Double,
        height: Double
    ): Rect {
        return Rect(
            minX = centerX - width / 2.0,
            minY = centerY - height / 2.0,
            maxX = centerX + width / 2.0,
            maxY = centerY + height / 2.0
        )
    }

    private fun escapeXml(text: String): String {
        return text
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;")
    }
}