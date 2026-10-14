package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ForecastTargetRules {
    private ForecastTargetRules() {}

    public static ForecastTargetValidator defaultForecastTargetValidator() {
        return new ForecastTargetValidator(
                new ArrayList<>(List.of(
                        new ForecastTargetCodePrefixRule("Q"),
                        new ForecastTargetRequiredSummaryRule("forecast target needs an entry"),
                        new ForecastTargetWindowDaysRangeRule(16, 32))));
    }
}
