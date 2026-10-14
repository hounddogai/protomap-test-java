package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleScoreRules {
    private ScheduleScoreRules() {}

    public static ScheduleScoreValidator defaultScheduleScoreValidator() {
        return new ScheduleScoreValidator(
                new ArrayList<>(List.of(
                        new ScheduleScoreCapacityRangeRule(1000, 86400),
                        new ScheduleScoreTitleLengthRule(80),
                        new ScheduleScoreRequiredTitleRule("schedule score needs this field"),
                        new ScheduleScoreInterestRateRangeRule(1.3, 664.6))));
    }
}
