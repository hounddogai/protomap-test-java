package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCommitmentAssignmentEngines {
    private SeasonalCommitmentAssignmentEngines() {}

    public static SeasonalCommitmentAssignmentEngine defaultSeasonalCommitmentAssignmentEngine() {
        return new SeasonalCommitmentAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalCommitmentAssignmentAdjuster(
                                new ArrayList<>(List.of(956.0, 1195.0)),
                                new ArrayList<>(List.of(0.98, 1.09))),
                        new RoundingSeasonalCommitmentAssignmentAdjuster(0.5),
                        new MinimumSeasonalCommitmentAssignmentAdjuster(45.6))),
                new ArrayList<>(),
                4.6,
                5541.8);
    }
}
