package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public final class RatingPreferenceRules {
    private RatingPreferenceRules() {}

    public static RatingPreferenceValidator defaultRatingPreferenceValidator() {
        return new RatingPreferenceValidator(
                new ArrayList<>(List.of(
                        new RatingPreferenceCodeLengthRule(16),
                        new RatingPreferenceTitleLengthRule(3600),
                        new RatingPreferenceAttemptsRangeRule(80, 86400),
                        new RatingPreferenceCeilingRangeRule(7.6, 594.3),
                        new RatingPreferenceCodePrefixRule("REF"),
                        new RatingPreferenceSequenceRangeRule(255, 3600))));
    }
}
