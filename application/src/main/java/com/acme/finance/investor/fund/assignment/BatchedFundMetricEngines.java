package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFundMetricEngines {
    private BatchedFundMetricEngines() {}

    public static BatchedFundMetricEngine defaultBatchedFundMetricEngine(Registry flags) {
        return new BatchedFundMetricEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedFundMetricAdjuster(13.0),
                        new RoundingBatchedFundMetricAdjuster(0.5),
                        new BatchedFundMetricBudgetOffsetAdjuster(1.62),
                        new CategoryBatchedFundMetricAdjuster(
                                new HashMap<>(Map.of("south", 0.75, "retail", 0.97, "north", 1.27))),
                        new CapBatchedFundMetricAdjuster(33212.0),
                        new FlaggedBatchedFundMetricAdjuster(flags, "batched-fund-metric-tiered", 4.9))),
                new ArrayList<>(),
                0.4,
                95073.5);
    }
}
