package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class RatingScheduleRules {
    private RatingScheduleRules() {}

    public static RatingScheduleValidator defaultRatingScheduleValidator() {
        return new RatingScheduleValidator(
                new ArrayList<>(List.of(
                        new RatingScheduleGraceDaysRangeRule(16, 120),
                        new RatingScheduleAmountRangeRule(0.2, 874.2),
                        new RatingScheduleAllowedCodeRule(new ArrayList<>()),
                        new RatingScheduleDescriptionLengthRule(32))));
    }
}
