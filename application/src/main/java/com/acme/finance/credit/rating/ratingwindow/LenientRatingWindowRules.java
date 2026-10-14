package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class LenientRatingWindowRules {
    private LenientRatingWindowRules() {}

    public static LenientRatingWindowValidator defaultLenientRatingWindowValidator() {
        return new LenientRatingWindowValidator(
                new ArrayList<>(List.of(
                        new LenientRatingWindowMinimumRangeRule(7.3, 2129.0),
                        new LenientRatingWindowAllowedReviewerRule(new ArrayList<>(List.of("strict"))),
                        new LenientRatingWindowLimitRangeRule(32, 120),
                        new LenientRatingWindowReviewerLengthRule(16),
                        new LenientRatingWindowRequiredReviewerRule("lenient rating window needs a value"))));
    }
}
