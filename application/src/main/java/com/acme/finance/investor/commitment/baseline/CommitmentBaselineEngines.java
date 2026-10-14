package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentBaselineEngines {
    private CommitmentBaselineEngines() {}

    public static CommitmentBaselineEngine defaultCommitmentBaselineEngine() {
        return new CommitmentBaselineEngine(
                new ArrayList<>(List.of(
                        new TieredCommitmentBaselineAdjuster(
                                new ArrayList<>(List.of(1658.0, 3323.0, 7269.0)),
                                new ArrayList<>(List.of(1.17, 1.08, 0.9))),
                        new RoundingCommitmentBaselineAdjuster(0.05),
                        new CapCommitmentBaselineAdjuster(5585.0),
                        new CommitmentBaselineInterestRateOffsetAdjuster(0.69))),
                new ArrayList<>(),
                0.8,
                79317.6);
    }
}
