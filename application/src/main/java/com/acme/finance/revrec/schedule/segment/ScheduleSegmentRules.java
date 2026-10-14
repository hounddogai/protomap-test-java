package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleSegmentRules {
    private ScheduleSegmentRules() {}

    public static ScheduleSegmentValidator defaultScheduleSegmentValidator() {
        return new ScheduleSegmentValidator(
                new ArrayList<>(List.of(
                        new ScheduleSegmentLedgerCodeLengthRule(120),
                        new ScheduleSegmentRequiredCodeRule("schedule segment needs an entry"),
                        new ScheduleSegmentRevisionRangeRule(32, 3600),
                        new ScheduleSegmentMinimumRangeRule(3.3, 4045.3),
                        new ScheduleSegmentCapacityRangeRule(80, 120))));
    }
}
