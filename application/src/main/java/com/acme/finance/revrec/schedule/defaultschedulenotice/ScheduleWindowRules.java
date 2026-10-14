package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleWindowRules {
    private ScheduleWindowRules() {}

    public static ScheduleWindowValidator defaultScheduleWindowValidator() {
        return new ScheduleWindowValidator(
                new ArrayList<>(List.of(
                        new ScheduleWindowStartsAtRangeRule(80, 3600),
                        new ScheduleWindowNameLengthRule(3600),
                        new ScheduleWindowDiscountRangeRule(8.3, 2966.6),
                        new ScheduleWindowRequiredTitleRule("schedule window needs a value"),
                        new ScheduleWindowRequiredCodeRule("schedule window needs a value"),
                        new ScheduleWindowWeightRangeRule(4.0, 1964.9))));
    }
}
