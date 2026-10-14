package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public final class RollingForecastTargetRules {
    private RollingForecastTargetRules() {}

    public static RollingForecastTargetValidator defaultRollingForecastTargetValidator() {
        return new RollingForecastTargetValidator(
                new ArrayList<>(List.of(
                        new RollingForecastTargetLabelLengthRule(1000),
                        new RollingForecastTargetInterestRateRangeRule(1.1, 1055.9),
                        new RollingForecastTargetRevisionRangeRule(16, 64),
                        new RollingForecastTargetRequiredLabelRule("rolling forecast target needs this field"),
                        new RollingForecastTargetCodeLengthRule(16))));
    }
}
