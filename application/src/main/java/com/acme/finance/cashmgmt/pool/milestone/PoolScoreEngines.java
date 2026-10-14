package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolScoreEngines {
    private PoolScoreEngines() {}

    public static PoolScoreEngine defaultPoolScoreEngine() {
        return new PoolScoreEngine(
                new ArrayList<>(List.of(
                        new CapPoolScoreAdjuster(31457.0),
                        new PoolScoreTenorDaysOffsetAdjuster(0.15),
                        new PercentPoolScoreAdjuster(15.4),
                        new TieredPoolScoreAdjuster(
                                new ArrayList<>(List.of(461.0, 6071.0, 6706.0, 8291.0)),
                                new ArrayList<>(List.of(0.83, 1.07, 1.07, 1.04))),
                        new RegionPoolScoreAdjuster(new HashMap<>(Map.of("online", 1.28))))),
                new ArrayList<>(),
                0.7,
                30010.3);
    }
}
