package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentSnapshotEngines {
    private CommitmentSnapshotEngines() {}

    public static CommitmentSnapshotEngine defaultCommitmentSnapshotEngine() {
        return new CommitmentSnapshotEngine(
                new ArrayList<>(List.of(
                        new CategoryCommitmentSnapshotAdjuster(new HashMap<>(Map.of("retail", 1.32, "west", 0.99))),
                        new CommitmentSnapshotWeightOffsetAdjuster(1.95),
                        new RoundingCommitmentSnapshotAdjuster(0.1),
                        new CapCommitmentSnapshotAdjuster(12742.0))),
                new ArrayList<>(),
                4.3,
                50799.9);
    }
}
