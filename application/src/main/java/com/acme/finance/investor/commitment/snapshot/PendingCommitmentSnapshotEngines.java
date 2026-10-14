package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingCommitmentSnapshotEngines {
    private PendingCommitmentSnapshotEngines() {}

    public static PendingCommitmentSnapshotEngine defaultPendingCommitmentSnapshotEngine(Registry flags) {
        return new PendingCommitmentSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingCommitmentSnapshotAdjuster(flags, "pending-commitment-snapshot-capped", -0.7),
                        new TieredPendingCommitmentSnapshotAdjuster(
                                new ArrayList<>(List.of(2946.0, 5093.0)),
                                new ArrayList<>(List.of(1.05, 1.09))),
                        new PendingCommitmentSnapshotPriorityOffsetAdjuster(0.58))),
                new ArrayList<>(),
                2.5,
                84073.7);
    }
}
