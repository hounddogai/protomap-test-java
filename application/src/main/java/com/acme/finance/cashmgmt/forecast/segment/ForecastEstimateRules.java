package com.acme.finance.cashmgmt.forecast.segment;

import java.util.ArrayList;
import java.util.List;

public final class ForecastEstimateRules {
    private ForecastEstimateRules() {}

    public static ForecastEstimateValidator defaultForecastEstimateValidator() {
        return new ForecastEstimateValidator(
                new ArrayList<>(List.of(
                        new ForecastEstimateCodeLengthRule(86400),
                        new ForecastEstimateCodePrefixRule("OPS"),
                        new ForecastEstimateRequiredTimezoneRule("forecast estimate needs a value"),
                        new ForecastEstimateTenorDaysRangeRule(80, 255),
                        new ForecastEstimateRequiredTitleRule("forecast estimate needs an entry"))));
    }
}
