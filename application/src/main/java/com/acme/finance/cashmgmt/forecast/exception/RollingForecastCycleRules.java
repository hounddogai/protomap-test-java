package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public final class RollingForecastCycleRules {
    private RollingForecastCycleRules() {}

    public static RollingForecastCycleValidator defaultRollingForecastCycleValidator() {
        return new RollingForecastCycleValidator(
                new ArrayList<>(List.of(
                        new RollingForecastCycleCodePrefixRule("ACM"),
                        new RollingForecastCycleRequiredCodeRule("rolling forecast cycle needs an entry"),
                        new RollingForecastCycleTitleLengthRule(1000))));
    }
}
