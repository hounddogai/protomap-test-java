package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCapitalCallForecastRules {
    private AdaptiveCapitalCallForecastRules() {}

    public static AdaptiveCapitalCallForecastValidator defaultAdaptiveCapitalCallForecastValidator() {
        return new AdaptiveCapitalCallForecastValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCapitalCallForecastRequiredTitleRule("adaptive capital call forecast needs this field"),
                        new AdaptiveCapitalCallForecastAttemptsRangeRule(32, 32),
                        new AdaptiveCapitalCallForecastRequiredCodeRule("adaptive capital call forecast needs this field"),
                        new AdaptiveCapitalCallForecastGraceDaysRangeRule(16, 120),
                        new AdaptiveCapitalCallForecastChecksumLengthRule(3600))));
    }
}
