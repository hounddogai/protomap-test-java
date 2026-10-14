package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFilingEstimateEngines {
    private BatchedFilingEstimateEngines() {}

    public static BatchedFilingEstimateEngine defaultBatchedFilingEstimateEngine() {
        return new BatchedFilingEstimateEngine(
                new ArrayList<>(List.of(
                        new LocaleBatchedFilingEstimateAdjuster(
                                new HashMap<>(Map.of("central", 0.73, "online", 1.28, "west", 0.96))),
                        new CapBatchedFilingEstimateAdjuster(40882.0),
                        new TieredBatchedFilingEstimateAdjuster(
                                new ArrayList<>(List.of(133.0, 1703.0, 7952.0)),
                                new ArrayList<>(List.of(0.85, 0.95, 1.0))),
                        new BatchedFilingEstimateQuantityOffsetAdjuster(1.51),
                        new PercentBatchedFilingEstimateAdjuster(-25.0))),
                new ArrayList<>(),
                2.3,
                67271.4);
    }
}
