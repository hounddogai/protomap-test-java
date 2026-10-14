package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleAssignmentEngines {
    private ScheduleAssignmentEngines() {}

    public static ScheduleAssignmentEngine defaultScheduleAssignmentEngine(Registry flags) {
        return new ScheduleAssignmentEngine(
                new ArrayList<>(List.of(
                        new LabelScheduleAssignmentAdjuster(new HashMap<>(Map.of("north", 1.39, "east", 1.09))),
                        new TieredScheduleAssignmentAdjuster(
                                new ArrayList<>(List.of(4868.0, 5153.0, 7875.0)),
                                new ArrayList<>(List.of(1.11, 1.07, 0.86))),
                        new MinimumScheduleAssignmentAdjuster(35.7),
                        new CapScheduleAssignmentAdjuster(12934.0),
                        new ScheduleAssignmentRevisionOffsetAdjuster(1.19),
                        new FlaggedScheduleAssignmentAdjuster(flags, "schedule-assignment-pending", 3.0))),
                new ArrayList<>(),
                1.8,
                26245.6);
    }
}
