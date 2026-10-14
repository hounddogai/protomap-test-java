package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedWithholdingEstimateEngines {
    private BatchedWithholdingEstimateEngines() {}

    public static BatchedWithholdingEstimateEngine defaultBatchedWithholdingEstimateEngine() {
        return new BatchedWithholdingEstimateEngine(
                new ArrayList<>(List.of(
                        new LabelBatchedWithholdingEstimateAdjuster(new HashMap<>(Map.of("east", 1.25))),
                        new CapBatchedWithholdingEstimateAdjuster(20976.0),
                        new RoundingBatchedWithholdingEstimateAdjuster(5.0))),
                new ArrayList<>(),
                3.8,
                75079.7);
    }
}
