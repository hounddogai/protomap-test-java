package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public final class RatingMappingRules {
    private RatingMappingRules() {}

    public static RatingMappingValidator defaultRatingMappingValidator() {
        return new RatingMappingValidator(
                new ArrayList<>(List.of(
                        new RatingMappingSummaryLengthRule(32),
                        new RatingMappingRequiredTitleRule("rating mapping needs a value"),
                        new RatingMappingAllowedCurrencyRule(new ArrayList<>(List.of("legacy", "seasonal"))),
                        new RatingMappingRequiredSegmentRule("rating mapping needs an entry"),
                        new RatingMappingSegmentLengthRule(86400))));
    }
}
