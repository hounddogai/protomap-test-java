package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPerformanceObligationExceptionEngines {
    private BatchedPerformanceObligationExceptionEngines() {}

    public static BatchedPerformanceObligationExceptionEngine defaultBatchedPerformanceObligationExceptionEngine(Registry flags) {
        return new BatchedPerformanceObligationExceptionEngine(
                new ArrayList<>(List.of(
                        new BatchedPerformanceObligationExceptionCreatedAtOffsetAdjuster(0.24),
                        new PercentBatchedPerformanceObligationExceptionAdjuster(-6.9),
                        new RoundingBatchedPerformanceObligationExceptionAdjuster(0.05),
                        new NameBatchedPerformanceObligationExceptionAdjuster(
                                new HashMap<>(Map.of("retail", 0.75, "central", 1.01, "south", 0.73))),
                        new CapBatchedPerformanceObligationExceptionAdjuster(13314.0),
                        new FlaggedBatchedPerformanceObligationExceptionAdjuster(
                                flags,
                                "batched-performance-obligation-exception-manual",
                                -5.2))),
                new ArrayList<>(),
                1.7,
                9469.2);
    }
}
