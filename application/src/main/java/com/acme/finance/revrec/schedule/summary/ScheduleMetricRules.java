package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleMetricRules {
    private ScheduleMetricRules() {}

    public static ScheduleMetricValidator defaultScheduleMetricValidator() {
        return new ScheduleMetricValidator(
                new ArrayList<>(List.of(
                        new ScheduleMetricCodePrefixRule("X"),
                        new ScheduleMetricRequiredCategoryRule("schedule metric needs a value"),
                        new ScheduleMetricLimitRangeRule(64, 120),
                        new ScheduleMetricTitleLengthRule(1000),
                        new ScheduleMetricRequiredTitleRule("schedule metric needs an entry"))));
    }
}
