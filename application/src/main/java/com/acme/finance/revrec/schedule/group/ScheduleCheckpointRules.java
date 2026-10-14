package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleCheckpointRules {
    private ScheduleCheckpointRules() {}

    public static ScheduleCheckpointValidator defaultScheduleCheckpointValidator() {
        return new ScheduleCheckpointValidator(
                new ArrayList<>(List.of(
                        new ScheduleCheckpointBatchSizeRangeRule(32, 86400),
                        new ScheduleCheckpointRequiredCodeRule("schedule checkpoint needs this field"),
                        new ScheduleCheckpointActiveGuardRule(120))));
    }
}
