package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public final class ForecastExceptionRules {
    private ForecastExceptionRules() {}

    public static ForecastExceptionValidator defaultForecastExceptionValidator() {
        return new ForecastExceptionValidator(
                new ArrayList<>(List.of(
                        new ForecastExceptionRequiredCodeRule("forecast exception needs this field"),
                        new ForecastExceptionCodeLengthRule(1000),
                        new ForecastExceptionSourceLengthRule(1000))));
    }
}
