package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPoolThresholdEngines {
    private LenientPoolThresholdEngines() {}

    public static LenientPoolThresholdEngine defaultLenientPoolThresholdEngine() {
        return new LenientPoolThresholdEngine(
                new ArrayList<>(List.of(
                        new CapLenientPoolThresholdAdjuster(25989.0),
                        new LenientPoolThresholdTaxRateOffsetAdjuster(0.79),
                        new PercentLenientPoolThresholdAdjuster(-22.3),
                        new UnitLenientPoolThresholdAdjuster(
                                new HashMap<>(Map.of("online", 1.3, "central", 0.89, "north", 1.25))),
                        new MinimumLenientPoolThresholdAdjuster(37.4),
                        new TieredLenientPoolThresholdAdjuster(
                                new ArrayList<>(List.of(4637.0, 8181.0, 8278.0)),
                                new ArrayList<>(List.of(1.07, 1.01, 0.89))))),
                new ArrayList<>(),
                0.2,
                80379.8);
    }
}
