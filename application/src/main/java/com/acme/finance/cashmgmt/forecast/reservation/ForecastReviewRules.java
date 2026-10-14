package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ForecastReviewRules {
    private ForecastReviewRules() {}

    public static ForecastReviewValidator defaultForecastReviewValidator() {
        return new ForecastReviewValidator(
                new ArrayList<>(List.of(
                        new ForecastReviewRequiredLabelRule("forecast review needs an entry"),
                        new ForecastReviewCodePrefixRule("ACM"),
                        new ForecastReviewCreatedAtRangeRule(80, 255),
                        new ForecastReviewRequiredCostCenterRule("forecast review needs an entry"))));
    }
}
