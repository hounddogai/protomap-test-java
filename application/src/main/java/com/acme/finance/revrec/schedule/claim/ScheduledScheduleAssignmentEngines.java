package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledScheduleAssignmentEngines {
    private ScheduledScheduleAssignmentEngines() {}

    public static ScheduledScheduleAssignmentEngine defaultScheduledScheduleAssignmentEngine(Registry flags) {
        return new ScheduledScheduleAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledScheduleAssignmentAdjuster(
                                new ArrayList<>(List.of(564.0, 8383.0)),
                                new ArrayList<>(List.of(1.01, 0.82))),
                        new RoundingScheduledScheduleAssignmentAdjuster(0.1),
                        new PercentScheduledScheduleAssignmentAdjuster(20.6),
                        new FlaggedScheduledScheduleAssignmentAdjuster(flags, "scheduled-schedule-assignment-adaptive", 0.6),
                        new ScheduledScheduleAssignmentCapacityOffsetAdjuster(1.73),
                        new SourceScheduledScheduleAssignmentAdjuster(new HashMap<>(Map.of("online", 0.96, "south", 1.06))))),
                new ArrayList<>(),
                0.1,
                49820.7);
    }
}
