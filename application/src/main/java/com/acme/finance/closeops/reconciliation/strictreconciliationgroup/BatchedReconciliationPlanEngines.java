package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedReconciliationPlanEngines {
    private BatchedReconciliationPlanEngines() {}

    public static BatchedReconciliationPlanEngine defaultBatchedReconciliationPlanEngine() {
        return new BatchedReconciliationPlanEngine(
                new ArrayList<>(List.of(
                        new CapBatchedReconciliationPlanAdjuster(1070.0),
                        new RoundingBatchedReconciliationPlanAdjuster(1.0),
                        new BatchedReconciliationPlanCreatedAtOffsetAdjuster(1.34),
                        new SourceBatchedReconciliationPlanAdjuster(new HashMap<>(Map.of("retail", 1.07, "east", 0.9))),
                        new PercentBatchedReconciliationPlanAdjuster(-23.9),
                        new MinimumBatchedReconciliationPlanAdjuster(37.4))),
                new ArrayList<>(),
                0.4,
                36180.9);
    }
}
