package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ForecastRequestRules {
    private ForecastRequestRules() {}

    public static ForecastRequestValidator defaultForecastRequestValidator() {
        return new ForecastRequestValidator(
                new ArrayList<>(List.of(
                        new ForecastRequestNameLengthRule(3600),
                        new ForecastRequestAllowedTimezoneRule(new ArrayList<>(List.of("default", "adaptive"))),
                        new ForecastRequestCodeLengthRule(1000),
                        new ForecastRequestRequiredCodeRule("forecast request needs this field"),
                        new ForecastRequestCostRangeRule(0.5, 2068.6))));
    }
}
