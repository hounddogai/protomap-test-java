package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentWindowEngines {
    private CommitmentWindowEngines() {}

    public static CommitmentWindowEngine defaultCommitmentWindowEngine() {
        return new CommitmentWindowEngine(
                new ArrayList<>(List.of(
                        new CommitmentWindowSequenceOffsetAdjuster(0.25),
                        new RoundingCommitmentWindowAdjuster(0.5),
                        new PercentCommitmentWindowAdjuster(21.6),
                        new TieredCommitmentWindowAdjuster(
                                new ArrayList<>(List.of(6845.0, 8484.0, 9308.0)),
                                new ArrayList<>(List.of(1.04, 1.05, 1.11))),
                        new MinimumCommitmentWindowAdjuster(29.5))),
                new ArrayList<>(),
                1.3,
                87025.1);
    }
}
