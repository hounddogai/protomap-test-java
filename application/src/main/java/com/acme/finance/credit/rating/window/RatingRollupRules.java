package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public final class RatingRollupRules {
    private RatingRollupRules() {}

    public static RatingRollupValidator defaultRatingRollupValidator() {
        return new RatingRollupValidator(
                new ArrayList<>(List.of(
                        new RatingRollupCodeLengthRule(86400),
                        new RatingRollupRequiredSourceRule("rating rollup needs this field"),
                        new RatingRollupArchivedGuardRule(4.6),
                        new RatingRollupFxRateRangeRule(9.3, 2958.6))));
    }
}
