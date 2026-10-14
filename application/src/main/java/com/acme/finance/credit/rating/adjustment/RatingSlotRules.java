package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RatingSlotRules {
    private RatingSlotRules() {}

    public static RatingSlotValidator defaultRatingSlotValidator() {
        return new RatingSlotValidator(
                new ArrayList<>(List.of(
                        new RatingSlotAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new RatingSlotCodePrefixRule("REF"),
                        new RatingSlotScoreRangeRule(0.6, 4282.7),
                        new RatingSlotRequiredCodeRule("rating slot needs an entry"),
                        new RatingSlotCodeLengthRule(32),
                        new RatingSlotRequiredNameRule("rating slot needs this field"))));
    }
}
