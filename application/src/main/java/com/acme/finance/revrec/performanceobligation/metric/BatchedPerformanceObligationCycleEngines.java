package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPerformanceObligationCycleEngines {
    private BatchedPerformanceObligationCycleEngines() {}

    public static BatchedPerformanceObligationCycleEngine defaultBatchedPerformanceObligationCycleEngine() {
        return new BatchedPerformanceObligationCycleEngine(
                new ArrayList<>(List.of(
                        new LocaleBatchedPerformanceObligationCycleAdjuster(
                                new HashMap<>(Map.of("south", 1.35, "online", 1.16))),
                        new PercentBatchedPerformanceObligationCycleAdjuster(-18.3),
                        new TieredBatchedPerformanceObligationCycleAdjuster(
                                new ArrayList<>(List.of(42.0, 6012.0, 7879.0)),
                                new ArrayList<>(List.of(1.09, 1.16, 1.11))),
                        new MinimumBatchedPerformanceObligationCycleAdjuster(43.9))),
                new ArrayList<>(),
                2.1,
                74159.2);
    }
}
