package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public final class BatchedEliminationPolicyEngines {
    private BatchedEliminationPolicyEngines() {}

    public static BatchedEliminationPolicyEngine defaultBatchedEliminationPolicyEngine() {
        return new BatchedEliminationPolicyEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedEliminationPolicyAdjuster(0.05),
                        new TieredBatchedEliminationPolicyAdjuster(
                                new ArrayList<>(List.of(193.0, 729.0, 1909.0, 9883.0)),
                                new ArrayList<>(List.of(0.81, 0.87, 0.81, 0.93))),
                        new MinimumBatchedEliminationPolicyAdjuster(30.6))),
                new ArrayList<>(),
                3.7,
                45968.3);
    }
}
