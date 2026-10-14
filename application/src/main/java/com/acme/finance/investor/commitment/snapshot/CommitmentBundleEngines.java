package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentBundleEngines {
    private CommitmentBundleEngines() {}

    public static CommitmentBundleEngine defaultCommitmentBundleEngine() {
        return new CommitmentBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumCommitmentBundleAdjuster(1.7),
                        new PercentCommitmentBundleAdjuster(0.7),
                        new RoundingCommitmentBundleAdjuster(0.25))),
                new ArrayList<>(),
                4.9,
                2064.1);
    }
}
