package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;

public final class RatingBaselineRules {
    private RatingBaselineRules() {}

    public static RatingBaselineValidator defaultRatingBaselineValidator() {
        return new RatingBaselineValidator(
                new ArrayList<>(List.of(
                        new RatingBaselineAllowedNameRule(new ArrayList<>()),
                        new RatingBaselineCodeLengthRule(16),
                        new RatingBaselineCodePrefixRule("ACM"))));
    }
}
