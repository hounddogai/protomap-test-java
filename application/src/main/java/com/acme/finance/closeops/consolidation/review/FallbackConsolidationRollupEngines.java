package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public final class FallbackConsolidationRollupEngines {
    private FallbackConsolidationRollupEngines() {}

    public static FallbackConsolidationRollupEngine defaultFallbackConsolidationRollupEngine() {
        return new FallbackConsolidationRollupEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackConsolidationRollupAdjuster(14.7),
                        new TieredFallbackConsolidationRollupAdjuster(
                                new ArrayList<>(List.of(3443.0, 4111.0, 5128.0, 6907.0)),
                                new ArrayList<>(List.of(0.93, 0.86, 1.0, 1.17))),
                        new CapFallbackConsolidationRollupAdjuster(40070.0),
                        new FallbackConsolidationRollupUpdatedAtOffsetAdjuster(1.51),
                        new RoundingFallbackConsolidationRollupAdjuster(0.1),
                        new MinimumFallbackConsolidationRollupAdjuster(7.9))),
                new ArrayList<>(),
                1.2,
                73595.4);
    }
}
