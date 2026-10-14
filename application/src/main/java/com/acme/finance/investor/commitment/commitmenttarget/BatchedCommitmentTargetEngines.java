package com.acme.finance.investor.commitment.commitmenttarget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCommitmentTargetEngines {
    private BatchedCommitmentTargetEngines() {}

    public static BatchedCommitmentTargetEngine defaultBatchedCommitmentTargetEngine() {
        return new BatchedCommitmentTargetEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedCommitmentTargetAdjuster(0.25),
                        new LocaleBatchedCommitmentTargetAdjuster(
                                new HashMap<>(Map.of("south", 0.79, "west", 1.08, "east", 0.92))),
                        new PercentBatchedCommitmentTargetAdjuster(15.9))),
                new ArrayList<>(),
                1.6,
                41855.2);
    }
}
