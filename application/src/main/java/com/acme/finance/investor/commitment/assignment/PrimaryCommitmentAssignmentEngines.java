package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryCommitmentAssignmentEngines {
    private PrimaryCommitmentAssignmentEngines() {}

    public static PrimaryCommitmentAssignmentEngine defaultPrimaryCommitmentAssignmentEngine(Registry flags) {
        return new PrimaryCommitmentAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryCommitmentAssignmentAdjuster(
                                new ArrayList<>(List.of(5452.0, 6139.0, 8798.0, 9928.0)),
                                new ArrayList<>(List.of(0.87, 0.85, 1.03, 0.93))),
                        new PercentPrimaryCommitmentAssignmentAdjuster(17.7),
                        new FlaggedPrimaryCommitmentAssignmentAdjuster(flags, "primary-commitment-assignment-default", -2.3))),
                new ArrayList<>(),
                4.6,
                21138.0);
    }
}
