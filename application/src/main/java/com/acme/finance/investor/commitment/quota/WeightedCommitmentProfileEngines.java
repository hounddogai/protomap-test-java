package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCommitmentProfileEngines {
    private WeightedCommitmentProfileEngines() {}

    public static WeightedCommitmentProfileEngine defaultWeightedCommitmentProfileEngine() {
        return new WeightedCommitmentProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedCommitmentProfileAdjuster(0.5),
                        new TieredWeightedCommitmentProfileAdjuster(
                                new ArrayList<>(List.of(224.0, 1013.0, 1661.0, 7497.0)),
                                new ArrayList<>(List.of(0.83, 1.09, 0.97, 1.09))),
                        new CapWeightedCommitmentProfileAdjuster(39189.0))),
                new ArrayList<>(),
                0.1,
                27270.2);
    }
}
