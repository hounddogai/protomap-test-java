package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public final class RatingForecastRules {
    private RatingForecastRules() {}

    public static RatingForecastValidator defaultRatingForecastValidator() {
        return new RatingForecastValidator(
                new ArrayList<>(List.of(
                        new RatingForecastPinnedGuardRule(255),
                        new RatingForecastRequiredCodeRule("rating forecast needs an entry"),
                        new RatingForecastRequiredFiscalPeriodRule("rating forecast needs an entry"))));
    }
}
