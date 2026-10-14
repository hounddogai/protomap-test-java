package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRatingForecastRules {
    private GlobalRatingForecastRules() {}

    public static GlobalRatingForecastValidator defaultGlobalRatingForecastValidator() {
        return new GlobalRatingForecastValidator(
                new ArrayList<>(List.of(
                        new GlobalRatingForecastRegionLengthRule(16),
                        new GlobalRatingForecastRequiredUnitRule("global rating forecast needs an entry"),
                        new GlobalRatingForecastRequiredRegionRule("global rating forecast needs an entry"))));
    }
}
