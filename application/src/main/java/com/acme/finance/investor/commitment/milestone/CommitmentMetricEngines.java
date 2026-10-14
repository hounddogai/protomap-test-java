package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentMetricEngines {
    private CommitmentMetricEngines() {}

    public static CommitmentMetricEngine defaultCommitmentMetricEngine(Registry flags) {
        return new CommitmentMetricEngine(
                new ArrayList<>(List.of(
                        new CapCommitmentMetricAdjuster(43717.0),
                        new FlaggedCommitmentMetricAdjuster(flags, "commitment-metric-adaptive", -1.4),
                        new RoundingCommitmentMetricAdjuster(0.1))),
                new ArrayList<>(),
                1.9,
                30830.0);
    }
}
