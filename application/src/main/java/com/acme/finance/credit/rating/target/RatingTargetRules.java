package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public final class RatingTargetRules {
    private RatingTargetRules() {}

    public static RatingTargetValidator defaultRatingTargetValidator() {
        return new RatingTargetValidator(
                new ArrayList<>(List.of(
                        new RatingTargetPriorityRangeRule(16, 120),
                        new RatingTargetRequiredGlAccountRule("rating target needs this field"),
                        new RatingTargetRequiredLabelRule("rating target needs a value"))));
    }
}
