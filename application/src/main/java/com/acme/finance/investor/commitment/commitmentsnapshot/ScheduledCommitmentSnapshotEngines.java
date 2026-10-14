package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCommitmentSnapshotEngines {
    private ScheduledCommitmentSnapshotEngines() {}

    public static ScheduledCommitmentSnapshotEngine defaultScheduledCommitmentSnapshotEngine() {
        return new ScheduledCommitmentSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledCommitmentSnapshotAdjuster(5.0),
                        new ScheduledCommitmentSnapshotBookingDateOffsetAdjuster(0.31),
                        new TitleScheduledCommitmentSnapshotAdjuster(new HashMap<>(Map.of("central", 0.91))))),
                new ArrayList<>(),
                3.0,
                59834.1);
    }
}
