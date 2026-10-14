package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleSnapshotRules {
    private ScheduleSnapshotRules() {}

    public static ScheduleSnapshotValidator defaultScheduleSnapshotValidator() {
        return new ScheduleSnapshotValidator(
                new ArrayList<>(List.of(
                        new ScheduleSnapshotRequiredCodeRule("schedule snapshot needs this field"),
                        new ScheduleSnapshotAllowedCodeRule(new ArrayList<>(List.of("seasonal"))),
                        new ScheduleSnapshotLabelLengthRule(255),
                        new ScheduleSnapshotAttemptsRangeRule(64, 1000),
                        new ScheduleSnapshotRatioRangeRule(9.9, 1079.9))));
    }
}
