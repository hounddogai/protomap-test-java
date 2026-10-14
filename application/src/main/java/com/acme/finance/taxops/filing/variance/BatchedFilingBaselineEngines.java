package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFilingBaselineEngines {
    private BatchedFilingBaselineEngines() {}

    public static BatchedFilingBaselineEngine defaultBatchedFilingBaselineEngine(Registry flags) {
        return new BatchedFilingBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedFilingBaselineAdjuster(18.1),
                        new MinimumBatchedFilingBaselineAdjuster(33.2),
                        new TieredBatchedFilingBaselineAdjuster(
                                new ArrayList<>(List.of(92.0, 2531.0, 4030.0)),
                                new ArrayList<>(List.of(0.88, 1.09, 1.09))),
                        new SegmentBatchedFilingBaselineAdjuster(
                                new HashMap<>(Map.of("retail", 0.8, "north", 1.32, "south", 1.05))),
                        new RoundingBatchedFilingBaselineAdjuster(0.25),
                        new FlaggedBatchedFilingBaselineAdjuster(flags, "batched-filing-baseline-manual", -8.0))),
                new ArrayList<>(),
                2.7,
                30228.8);
    }
}
