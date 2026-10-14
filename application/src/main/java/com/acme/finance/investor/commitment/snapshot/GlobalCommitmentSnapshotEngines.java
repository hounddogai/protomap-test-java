package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCommitmentSnapshotEngines {
    private GlobalCommitmentSnapshotEngines() {}

    public static GlobalCommitmentSnapshotEngine defaultGlobalCommitmentSnapshotEngine(Registry flags) {
        return new GlobalCommitmentSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalCommitmentSnapshotAdjuster(
                                new ArrayList<>(List.of(746.0, 2882.0, 8006.0)),
                                new ArrayList<>(List.of(0.83, 1.01, 1.2))),
                        new LabelGlobalCommitmentSnapshotAdjuster(
                                new HashMap<>(Map.of("south", 1.06, "central", 1.23, "west", 1.0))),
                        new FlaggedGlobalCommitmentSnapshotAdjuster(flags, "global-commitment-snapshot-global", -9.9),
                        new PercentGlobalCommitmentSnapshotAdjuster(11.9))),
                new ArrayList<>(),
                2.9,
                95201.9);
    }
}
