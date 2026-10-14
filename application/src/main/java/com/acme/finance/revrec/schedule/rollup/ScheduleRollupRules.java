package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleRollupRules {
    private ScheduleRollupRules() {}

    public static ScheduleRollupValidator defaultScheduleRollupValidator() {
        return new ScheduleRollupValidator(
                new ArrayList<>(List.of(
                        new ScheduleRollupSegmentLengthRule(1000),
                        new ScheduleRollupRequiredCodeRule("schedule rollup needs this field"),
                        new ScheduleRollupRequiredSegmentRule("schedule rollup needs this field"),
                        new ScheduleRollupRequiredCountryRule("schedule rollup needs this field"),
                        new ScheduleRollupBookingDateRangeRule(120, 86400),
                        new ScheduleRollupCountryLengthRule(120))));
    }
}
