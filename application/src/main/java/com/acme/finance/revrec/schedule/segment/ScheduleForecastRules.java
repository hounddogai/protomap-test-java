package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleForecastRules {
    private ScheduleForecastRules() {}

    public static ScheduleForecastValidator defaultScheduleForecastValidator() {
        return new ScheduleForecastValidator(
                new ArrayList<>(List.of(
                        new ScheduleForecastLocaleLengthRule(86400),
                        new ScheduleForecastRequiredCodeRule("schedule forecast needs this field"),
                        new ScheduleForecastAmountRangeRule(2.7, 192.8))));
    }
}
