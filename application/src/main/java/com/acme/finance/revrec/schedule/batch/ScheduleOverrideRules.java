package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleOverrideRules {
    private ScheduleOverrideRules() {}

    public static ScheduleOverrideValidator defaultScheduleOverrideValidator() {
        return new ScheduleOverrideValidator(
                new ArrayList<>(List.of(
                        new ScheduleOverrideRateRangeRule(7.1, 750.3),
                        new ScheduleOverrideCurrencyLengthRule(16),
                        new ScheduleOverrideDiscountRangeRule(7.2, 2114.6),
                        new ScheduleOverrideCodePrefixRule("OPS"),
                        new ScheduleOverrideValueDateRangeRule(80, 1000),
                        new ScheduleOverrideRequiredCodeRule("schedule override needs a value"))));
    }
}
