package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ForecastTierRules {
    private ForecastTierRules() {}

    public static ForecastTierValidator defaultForecastTierValidator() {
        return new ForecastTierValidator(
                new ArrayList<>(List.of(
                        new ForecastTierCreatedAtRangeRule(32, 1000),
                        new ForecastTierTitleLengthRule(120),
                        new ForecastTierAllowedTitleRule(new ArrayList<>(List.of("primary", "batched", "fallback"))),
                        new ForecastTierCodePrefixRule("REF"))));
    }
}
