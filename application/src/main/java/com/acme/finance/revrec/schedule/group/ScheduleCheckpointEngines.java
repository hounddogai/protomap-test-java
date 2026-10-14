package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleCheckpointEngines {
    private ScheduleCheckpointEngines() {}

    public static ScheduleCheckpointEngine defaultScheduleCheckpointEngine() {
        return new ScheduleCheckpointEngine(
                new ArrayList<>(List.of(
                        new ScheduleCheckpointGraceDaysOffsetAdjuster(1.6),
                        new CapScheduleCheckpointAdjuster(4887.0),
                        new TieredScheduleCheckpointAdjuster(
                                new ArrayList<>(List.of(1379.0, 4195.0, 5652.0, 7070.0)),
                                new ArrayList<>(List.of(0.89, 0.85, 0.99, 0.97))),
                        new MinimumScheduleCheckpointAdjuster(19.3))),
                new ArrayList<>(),
                1.5,
                92574.4);
    }
}
