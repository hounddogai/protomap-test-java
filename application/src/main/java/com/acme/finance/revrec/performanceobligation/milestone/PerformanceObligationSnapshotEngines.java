package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationSnapshotEngines {
    private PerformanceObligationSnapshotEngines() {}

    public static PerformanceObligationSnapshotEngine defaultPerformanceObligationSnapshotEngine() {
        return new PerformanceObligationSnapshotEngine(
                new ArrayList<>(List.of(
                        new TitlePerformanceObligationSnapshotAdjuster(
                                new HashMap<>(Map.of("east", 1.18, "west", 0.89, "north", 1.07))),
                        new PerformanceObligationSnapshotLimitOffsetAdjuster(0.88),
                        new MinimumPerformanceObligationSnapshotAdjuster(45.6),
                        new RoundingPerformanceObligationSnapshotAdjuster(1.0))),
                new ArrayList<>(),
                1.7,
                66624.8);
    }
}
