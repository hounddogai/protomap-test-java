package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCommitmentThresholdEngines {
    private ScheduledCommitmentThresholdEngines() {}

    public static ScheduledCommitmentThresholdEngine defaultScheduledCommitmentThresholdEngine(Registry flags) {
        return new ScheduledCommitmentThresholdEngine(
                new ArrayList<>(List.of(
                        new CapScheduledCommitmentThresholdAdjuster(14180.0),
                        new FlaggedScheduledCommitmentThresholdAdjuster(flags, "scheduled-commitment-threshold-batched", 7.5),
                        new LabelScheduledCommitmentThresholdAdjuster(
                                new HashMap<>(Map.of("south", 0.88, "north", 1.18, "central", 1.06))),
                        new ScheduledCommitmentThresholdGraceDaysOffsetAdjuster(1.34),
                        new RoundingScheduledCommitmentThresholdAdjuster(5.0))),
                new ArrayList<>(),
                1.3,
                59630.7);
    }
}
