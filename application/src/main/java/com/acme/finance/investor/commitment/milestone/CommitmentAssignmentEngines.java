package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentAssignmentEngines {
    private CommitmentAssignmentEngines() {}

    public static CommitmentAssignmentEngine defaultCommitmentAssignmentEngine() {
        return new CommitmentAssignmentEngine(
                new ArrayList<>(List.of(
                        new LabelCommitmentAssignmentAdjuster(new HashMap<>(Map.of("south", 0.74))),
                        new MinimumCommitmentAssignmentAdjuster(16.5),
                        new CapCommitmentAssignmentAdjuster(21734.0),
                        new CommitmentAssignmentInterestRateOffsetAdjuster(1.2))),
                new ArrayList<>(),
                0.1,
                26611.0);
    }
}
