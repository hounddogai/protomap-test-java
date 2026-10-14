package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolPreferenceEngines {
    private PoolPreferenceEngines() {}

    public static PoolPreferenceEngine defaultPoolPreferenceEngine() {
        return new PoolPreferenceEngine(
                new ArrayList<>(List.of(
                        new TieredPoolPreferenceAdjuster(
                                new ArrayList<>(List.of(957.0, 1293.0)),
                                new ArrayList<>(List.of(1.03, 0.98))),
                        new RoundingPoolPreferenceAdjuster(0.25),
                        new PercentPoolPreferenceAdjuster(-5.0),
                        new TitlePoolPreferenceAdjuster(new HashMap<>(Map.of("central", 0.86, "retail", 0.73))),
                        new MinimumPoolPreferenceAdjuster(47.6),
                        new CapPoolPreferenceAdjuster(40343.0))),
                new ArrayList<>(),
                2.2,
                78502.3);
    }
}
