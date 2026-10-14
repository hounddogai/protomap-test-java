package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalConsolidationRollupEngines {
    private SeasonalConsolidationRollupEngines() {}

    public static SeasonalConsolidationRollupEngine defaultSeasonalConsolidationRollupEngine() {
        return new SeasonalConsolidationRollupEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalConsolidationRollupAdjuster(
                                new ArrayList<>(List.of(2465.0, 5719.0, 6433.0, 9675.0)),
                                new ArrayList<>(List.of(1.08, 0.84, 0.97, 0.98))),
                        new MinimumSeasonalConsolidationRollupAdjuster(44.2),
                        new RoundingSeasonalConsolidationRollupAdjuster(0.5),
                        new CapSeasonalConsolidationRollupAdjuster(42805.0),
                        new SeasonalConsolidationRollupRatioOffsetAdjuster(0.61))),
                new ArrayList<>(),
                1.6,
                91773.8);
    }
}
