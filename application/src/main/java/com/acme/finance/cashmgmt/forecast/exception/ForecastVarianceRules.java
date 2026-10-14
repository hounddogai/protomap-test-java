package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public final class ForecastVarianceRules {
    private ForecastVarianceRules() {}

    public static ForecastVarianceValidator defaultForecastVarianceValidator() {
        return new ForecastVarianceValidator(
                new ArrayList<>(List.of(
                        new ForecastVarianceTitleLengthRule(16),
                        new ForecastVarianceCodeLengthRule(32),
                        new ForecastVarianceRequiredUnitRule("forecast variance needs a value"),
                        new ForecastVarianceFiscalPeriodLengthRule(16),
                        new ForecastVarianceCapacityRangeRule(80, 120))));
    }
}
