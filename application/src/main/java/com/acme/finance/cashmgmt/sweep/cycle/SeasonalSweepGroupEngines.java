package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalSweepGroupEngines {
    private SeasonalSweepGroupEngines() {}

    public static SeasonalSweepGroupEngine defaultSeasonalSweepGroupEngine(Registry flags) {
        return new SeasonalSweepGroupEngine(
                new ArrayList<>(List.of(
                        new MinimumSeasonalSweepGroupAdjuster(20.0),
                        new FlaggedSeasonalSweepGroupAdjuster(flags, "seasonal-sweep-group-global", -7.3),
                        new SeasonalSweepGroupLimitOffsetAdjuster(1.98),
                        new RoundingSeasonalSweepGroupAdjuster(0.05),
                        new PercentSeasonalSweepGroupAdjuster(-12.5),
                        new TieredSeasonalSweepGroupAdjuster(
                                new ArrayList<>(List.of(3874.0, 7813.0, 8830.0, 9695.0)),
                                new ArrayList<>(List.of(1.15, 1.11, 1.1, 0.94))))),
                new ArrayList<>(),
                4.6,
                70701.6);
    }
}
