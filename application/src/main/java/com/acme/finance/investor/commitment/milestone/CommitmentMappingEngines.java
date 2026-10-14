package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentMappingEngines {
    private CommitmentMappingEngines() {}

    public static CommitmentMappingEngine defaultCommitmentMappingEngine() {
        return new CommitmentMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumCommitmentMappingAdjuster(1.9),
                        new RoundingCommitmentMappingAdjuster(0.1),
                        new PercentCommitmentMappingAdjuster(20.5))),
                new ArrayList<>(),
                2.5,
                39607.6);
    }
}
