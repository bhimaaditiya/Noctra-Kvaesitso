package de.mm20.launcher2.themes.colors

import de.mm20.launcher2.themes.DefaultThemeId
import java.util.UUID

val EclipseThemeId = UUID(0L, 10L)
val RebellionThemeId = UUID(0L, 11L)
val DualityThemeId = UUID(0L, 12L)

private fun noctraScheme(
    accent: Long,
    accentSoft: Long,
    background: Long,
    surface: Long,
    raised: Long,
    text: Long,
    muted: Long,
): ColorScheme = DefaultDarkColorScheme.copy(
    primary = StaticColor(accent.toInt()),
    onPrimary = StaticColor(0xFF06101D.toInt()),
    primaryContainer = StaticColor(accentSoft.toInt()),
    onPrimaryContainer = StaticColor(0xFFF4F8FF.toInt()),
    secondary = StaticColor(accentSoft.toInt()),
    onSecondary = StaticColor(0xFFF5F7FC.toInt()),
    secondaryContainer = StaticColor(raised.toInt()),
    onSecondaryContainer = StaticColor(text.toInt()),
    tertiary = StaticColor(0xFFB7C9E8.toInt()),
    onTertiary = StaticColor(0xFF101827.toInt()),
    surface = StaticColor(surface.toInt()),
    onSurface = StaticColor(text.toInt()),
    onSurfaceVariant = StaticColor(muted.toInt()),
    outline = StaticColor(0xFF52627A.toInt()),
    outlineVariant = StaticColor(0xFF29364B.toInt()),
    surfaceDim = StaticColor(background.toInt()),
    surfaceBright = StaticColor(raised.toInt()),
    surfaceContainerLowest = StaticColor(background.toInt()),
    surfaceContainerLow = StaticColor(surface.toInt()),
    surfaceContainer = StaticColor(raised.toInt()),
    surfaceContainerHigh = StaticColor(0xFF1A2940.toInt()),
    surfaceContainerHighest = StaticColor(0xFF22334D.toInt()),
    background = StaticColor(background.toInt()),
    onBackground = StaticColor(text.toInt()),
    surfaceTint = StaticColor(accent.toInt()),
    surfaceVariant = StaticColor(raised.toInt()),
)

val EclipseColors = Colors(
    id = EclipseThemeId,
    builtIn = true,
    name = "NOCTRA • ECLIPSE",
    corePalette = EmptyCorePalette,
    lightColorScheme = DefaultLightColorScheme.copy(
        primary = StaticColor(0xFF1769AA.toInt()),
        secondary = StaticColor(0xFF4B79A8.toInt()),
        tertiary = StaticColor(0xFF526C91.toInt()),
    ),
    darkColorScheme = noctraScheme(
        accent = 0xFF56B7FF,
        accentSoft = 0xFF17446D,
        background = 0xFF070D18,
        surface = 0xFF0C1626,
        raised = 0xFF122238,
        text = 0xFFEAF4FF,
        muted = 0xFF9CB2CA,
    ),
)

val RebellionColors = Colors(
    id = RebellionThemeId,
    builtIn = true,
    name = "NOCTRA • REBELLION",
    corePalette = EmptyCorePalette,
    lightColorScheme = DefaultLightColorScheme.copy(
        primary = StaticColor(0xFFB51F32.toInt()),
        secondary = StaticColor(0xFF7C2633.toInt()),
        tertiary = StaticColor(0xFF5A2530.toInt()),
    ),
    darkColorScheme = noctraScheme(
        accent = 0xFFFF4055,
        accentSoft = 0xFF681D2A,
        background = 0xFF10090D,
        surface = 0xFF1A0E14,
        raised = 0xFF29131D,
        text = 0xFFFFF0F1,
        muted = 0xFFD0AAB0,
    ),
)

val DualityColors = Colors(
    id = DualityThemeId,
    builtIn = true,
    name = "NOCTRA • DUALITY",
    corePalette = EmptyCorePalette,
    lightColorScheme = DefaultLightColorScheme.copy(
        primary = StaticColor(0xFF5546A8.toInt()),
        secondary = StaticColor(0xFFB52C49.toInt()),
        tertiary = StaticColor(0xFF286E9D.toInt()),
    ),
    darkColorScheme = noctraScheme(
        accent = 0xFF9B8CFF,
        accentSoft = 0xFF493A78,
        background = 0xFF0C0A16,
        surface = 0xFF151124,
        raised = 0xFF211A35,
        text = 0xFFF5F0FF,
        muted = 0xFFB9ADD1,
    ).copy(
        secondary = StaticColor(0xFFFF526B.toInt()),
        secondaryContainer = StaticColor(0xFF542033.toInt()),
        tertiary = StaticColor(0xFF55B9F2.toInt()),
    ),
)
