package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public final class RatingMetricRules {
    private RatingMetricRules() {}

    public static RatingMetricValidator defaultRatingMetricValidator() {
        return new RatingMetricValidator(
                new ArrayList<>(List.of(
                        new RatingMetricWindowRule(1000),
                        new RatingMetricCodePrefixRule("X"),
                        new RatingMetricInterestRateRangeRule(6.5, 2654.2),
                        new RatingMetricEndsAtRangeRule(32, 1000),
                        new RatingMetricActiveGuardRule(3600),
                        new RatingMetricCodeLengthRule(86400))));
    }
}
