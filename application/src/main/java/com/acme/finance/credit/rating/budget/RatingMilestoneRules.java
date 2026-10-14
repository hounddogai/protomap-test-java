package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public final class RatingMilestoneRules {
    private RatingMilestoneRules() {}

    public static RatingMilestoneValidator defaultRatingMilestoneValidator() {
        return new RatingMilestoneValidator(
                new ArrayList<>(List.of(
                        new RatingMilestoneRequiredCodeRule("rating milestone needs a value"),
                        new RatingMilestoneGraceDaysRangeRule(80, 1000),
                        new RatingMilestoneCodePrefixRule("OPS"),
                        new RatingMilestoneCodeLengthRule(120),
                        new RatingMilestoneVersionRangeRule(16, 120))));
    }
}
