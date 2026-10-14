package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleSnapshotEngines {
    private ScheduleSnapshotEngines() {}

    public static ScheduleSnapshotEngine defaultScheduleSnapshotEngine() {
        return new ScheduleSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduleSnapshotAdjuster(46.7),
                        new ScheduleSnapshotRatioOffsetAdjuster(0.48),
                        new CapScheduleSnapshotAdjuster(20293.0),
                        new PercentScheduleSnapshotAdjuster(22.2),
                        new NameScheduleSnapshotAdjuster(new HashMap<>(Map.of("central", 0.95))))),
                new ArrayList<>(),
                2.8,
                36617.8);
    }
}
