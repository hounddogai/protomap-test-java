package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RatingAdjustmentRules {
    private RatingAdjustmentRules() {}

    public static RatingAdjustmentValidator defaultRatingAdjustmentValidator() {
        return new RatingAdjustmentValidator(
                new ArrayList<>(List.of(
                        new RatingAdjustmentCodePrefixRule("X"),
                        new RatingAdjustmentScoreRangeRule(6.5, 733.7),
                        new RatingAdjustmentLedgerCodeLengthRule(80),
                        new RatingAdjustmentRequiredDescriptionRule("rating adjustment needs a value"),
                        new RatingAdjustmentCreatedAtRangeRule(120, 3600),
                        new RatingAdjustmentAllowedCodeRule(new ArrayList<>(List.of("rolling"))))));
    }
}
