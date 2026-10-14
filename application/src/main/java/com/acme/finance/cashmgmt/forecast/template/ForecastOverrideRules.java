package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public final class ForecastOverrideRules {
    private ForecastOverrideRules() {}

    public static ForecastOverrideValidator defaultForecastOverrideValidator() {
        return new ForecastOverrideValidator(
                new ArrayList<>(List.of(
                        new ForecastOverridePrincipalRangeRule(1.3, 4791.2),
                        new ForecastOverrideCodePrefixRule("Q"),
                        new ForecastOverrideRequiredGlAccountRule("forecast override needs an entry"),
                        new ForecastOverrideInterestRateRangeRule(2.8, 1438.9),
                        new ForecastOverrideRequiredNameRule("forecast override needs this field"))));
    }
}
