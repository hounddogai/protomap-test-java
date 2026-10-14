package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public final class RatingThresholdRules {
    private RatingThresholdRules() {}

    public static RatingThresholdValidator defaultRatingThresholdValidator() {
        return new RatingThresholdValidator(
                new ArrayList<>(List.of(
                        new RatingThresholdRequiredCodeRule("rating threshold needs an entry"),
                        new RatingThresholdThresholdRangeRule(9.3, 3270.1),
                        new RatingThresholdRevisionRangeRule(120, 255),
                        new RatingThresholdCodeLengthRule(120),
                        new RatingThresholdAllowedCodeRule(new ArrayList<>(List.of("capped", "scheduled", "rolling"))))));
    }
}
