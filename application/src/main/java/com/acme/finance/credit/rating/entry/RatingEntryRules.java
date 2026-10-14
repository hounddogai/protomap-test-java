package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public final class RatingEntryRules {
    private RatingEntryRules() {}

    public static RatingEntryValidator defaultRatingEntryValidator() {
        return new RatingEntryValidator(
                new ArrayList<>(List.of(
                        new RatingEntryCodePrefixRule("REF"),
                        new RatingEntryTitleLengthRule(120),
                        new RatingEntrySequenceRangeRule(32, 255),
                        new RatingEntryFxRateRangeRule(2.2, 2860.6),
                        new RatingEntryAllowedCodeRule(new ArrayList<>()),
                        new RatingEntryMaximumRangeRule(2.5, 1904.8))));
    }
}
