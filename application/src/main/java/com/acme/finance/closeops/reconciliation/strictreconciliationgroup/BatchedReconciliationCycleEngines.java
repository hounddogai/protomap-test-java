package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedReconciliationCycleEngines {
    private BatchedReconciliationCycleEngines() {}

    public static BatchedReconciliationCycleEngine defaultBatchedReconciliationCycleEngine(Registry flags) {
        return new BatchedReconciliationCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedReconciliationCycleAdjuster(flags, "batched-reconciliation-cycle-seasonal", -1.1),
                        new SegmentBatchedReconciliationCycleAdjuster(
                                new HashMap<>(Map.of("west", 1.07, "central", 0.88, "north", 1.31))),
                        new TieredBatchedReconciliationCycleAdjuster(
                                new ArrayList<>(List.of(2925.0, 3467.0, 3670.0, 7777.0)),
                                new ArrayList<>(List.of(1.12, 1.14, 0.92, 1.12))),
                        new RoundingBatchedReconciliationCycleAdjuster(0.05),
                        new BatchedReconciliationCycleLimitOffsetAdjuster(1.38),
                        new PercentBatchedReconciliationCycleAdjuster(18.6))),
                new ArrayList<>(),
                3.4,
                71789.3);
    }
}
