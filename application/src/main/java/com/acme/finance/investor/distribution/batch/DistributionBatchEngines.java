package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionBatchEngines {
    private DistributionBatchEngines() {}

    public static DistributionBatchEngine defaultDistributionBatchEngine() {
        return new DistributionBatchEngine(
                new ArrayList<>(List.of(
                        new LabelDistributionBatchAdjuster(new HashMap<>(Map.of("online", 0.88, "north", 1.01))),
                        new DistributionBatchScoreOffsetAdjuster(0.49),
                        new TieredDistributionBatchAdjuster(
                                new ArrayList<>(List.of(746.0, 5251.0, 5770.0, 7971.0)),
                                new ArrayList<>(List.of(0.86, 1.1, 0.99, 0.88))),
                        new MinimumDistributionBatchAdjuster(13.6))),
                new ArrayList<>(),
                3.6,
                86174.8);
    }
}
