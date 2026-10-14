package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ForecastDigestRules {
    private ForecastDigestRules() {}

    public static ForecastDigestValidator defaultForecastDigestValidator() {
        return new ForecastDigestValidator(
                new ArrayList<>(List.of(
                        new ForecastDigestRequiredLocaleRule("forecast digest needs a value"),
                        new ForecastDigestTenorDaysRangeRule(32, 32),
                        new ForecastDigestPhoneLengthRule(86400),
                        new ForecastDigestTaxRateRangeRule(2.5, 1899.9),
                        new ForecastDigestCodeLengthRule(1000))));
    }
}
