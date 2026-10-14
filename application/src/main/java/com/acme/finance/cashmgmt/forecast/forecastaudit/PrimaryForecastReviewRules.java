package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryForecastReviewRules {
    private PrimaryForecastReviewRules() {}

    public static PrimaryForecastReviewValidator defaultPrimaryForecastReviewValidator() {
        return new PrimaryForecastReviewValidator(
                new ArrayList<>(List.of(
                        new PrimaryForecastReviewMinimumRangeRule(5.2, 3630.7),
                        new PrimaryForecastReviewCodePrefixRule("X"),
                        new PrimaryForecastReviewRequiredTitleRule("primary forecast review needs a value"),
                        new PrimaryForecastReviewActiveGuardRule(32),
                        new PrimaryForecastReviewAllowedOwnerIdRule(new ArrayList<>(List.of("batched", "strict", "capped"))))));
    }
}
