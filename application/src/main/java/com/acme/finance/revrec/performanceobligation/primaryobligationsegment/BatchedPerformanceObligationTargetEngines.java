package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPerformanceObligationTargetEngines {
    private BatchedPerformanceObligationTargetEngines() {}

    public static BatchedPerformanceObligationTargetEngine defaultBatchedPerformanceObligationTargetEngine(Registry flags) {
        return new BatchedPerformanceObligationTargetEngine(
                new ArrayList<>(List.of(
                        new CapBatchedPerformanceObligationTargetAdjuster(36179.0),
                        new TieredBatchedPerformanceObligationTargetAdjuster(
                                new ArrayList<>(List.of(506.0, 4301.0, 4833.0)),
                                new ArrayList<>(List.of(1.13, 0.93, 0.96))),
                        new FlaggedBatchedPerformanceObligationTargetAdjuster(
                                flags,
                                "batched-performance-obligation-target-rolling",
                                5.9),
                        new PercentBatchedPerformanceObligationTargetAdjuster(-5.7),
                        new MinimumBatchedPerformanceObligationTargetAdjuster(43.1))),
                new ArrayList<>(),
                4.9,
                2408.7);
    }
}
