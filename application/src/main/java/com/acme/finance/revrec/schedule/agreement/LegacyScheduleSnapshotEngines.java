package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScheduleSnapshotEngines {
    private LegacyScheduleSnapshotEngines() {}

    public static LegacyScheduleSnapshotEngine defaultLegacyScheduleSnapshotEngine() {
        return new LegacyScheduleSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyScheduleSnapshotAdjuster(6.3),
                        new RoundingLegacyScheduleSnapshotAdjuster(0.25),
                        new CapLegacyScheduleSnapshotAdjuster(33159.0))),
                new ArrayList<>(),
                1.3,
                74559.7);
    }
}
