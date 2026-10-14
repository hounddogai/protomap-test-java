package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public final class RatingAssignmentRules {
    private RatingAssignmentRules() {}

    public static RatingAssignmentValidator defaultRatingAssignmentValidator() {
        return new RatingAssignmentValidator(
                new ArrayList<>(List.of(
                        new RatingAssignmentRequiredCodeRule("rating assignment needs this field"),
                        new RatingAssignmentCodePrefixRule("OPS"),
                        new RatingAssignmentFloorValueRangeRule(7.9, 4228.3))));
    }
}
