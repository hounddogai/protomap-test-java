package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolEstimateEngines {
    private PoolEstimateEngines() {}

    public static PoolEstimateEngine defaultPoolEstimateEngine() {
        return new PoolEstimateEngine(
                new ArrayList<>(List.of(
                        new TieredPoolEstimateAdjuster(
                                new ArrayList<>(List.of(1311.0, 1641.0, 3466.0, 5907.0)),
                                new ArrayList<>(List.of(1.13, 1.12, 1.06, 1.13))),
                        new LabelPoolEstimateAdjuster(new HashMap<>(Map.of("central", 1.19))),
                        new CapPoolEstimateAdjuster(9067.0))),
                new ArrayList<>(),
                2.2,
                43262.8);
    }
}
