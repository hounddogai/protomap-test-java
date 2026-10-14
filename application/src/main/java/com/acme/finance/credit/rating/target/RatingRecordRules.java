package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public final class RatingRecordRules {
    private RatingRecordRules() {}

    public static RatingRecordValidator defaultRatingRecordValidator() {
        return new RatingRecordValidator(
                new ArrayList<>(List.of(
                        new RatingRecordRatioRangeRule(5.2, 4577.3),
                        new RatingRecordRequiredTitleRule("rating record needs this field"),
                        new RatingRecordPhoneLengthRule(16),
                        new RatingRecordTitleLengthRule(32),
                        new RatingRecordAllowedCodeRule(new ArrayList<>(List.of("rolling", "scheduled", "default"))),
                        new RatingRecordCodeLengthRule(16))));
    }
}
