package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public final class ForecastGroupRules {
    private ForecastGroupRules() {}

    public static ForecastGroupValidator defaultForecastGroupValidator() {
        return new ForecastGroupValidator(
                new ArrayList<>(List.of(
                        new ForecastGroupAttemptsRangeRule(16, 80),
                        new ForecastGroupChecksumLengthRule(120),
                        new ForecastGroupDiscountRangeRule(4.6, 3010.0),
                        new ForecastGroupRevisionRangeRule(255, 3600))));
    }
}
