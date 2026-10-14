package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedEliminationVarianceEngines {
    private BatchedEliminationVarianceEngines() {}

    public static BatchedEliminationVarianceEngine defaultBatchedEliminationVarianceEngine() {
        return new BatchedEliminationVarianceEngine(
                new ArrayList<>(List.of(
                        new BatchedEliminationVarianceBudgetOffsetAdjuster(1.14),
                        new CapBatchedEliminationVarianceAdjuster(38554.0),
                        new NameBatchedEliminationVarianceAdjuster(new HashMap<>(Map.of("north", 0.9))),
                        new TieredBatchedEliminationVarianceAdjuster(
                                new ArrayList<>(List.of(5241.0, 5960.0)),
                                new ArrayList<>(List.of(0.9, 1.18))),
                        new MinimumBatchedEliminationVarianceAdjuster(36.2))),
                new ArrayList<>(),
                3.7,
                67009.3);
    }
}
