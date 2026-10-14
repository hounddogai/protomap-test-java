package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCommitmentThresholdEngines {
    private DefaultCommitmentThresholdEngines() {}

    public static DefaultCommitmentThresholdEngine defaultDefaultCommitmentThresholdEngine() {
        return new DefaultCommitmentThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultCommitmentThresholdAdjuster(0.05),
                        new PercentDefaultCommitmentThresholdAdjuster(8.4),
                        new DefaultCommitmentThresholdRevisionOffsetAdjuster(0.91))),
                new ArrayList<>(),
                2.6,
                99841.1);
    }
}
