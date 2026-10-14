package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingRecordRules {
    private AdaptiveRatingRecordRules() {}

    public static AdaptiveRatingRecordValidator defaultAdaptiveRatingRecordValidator() {
        return new AdaptiveRatingRecordValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRatingRecordSequenceRangeRule(120, 1000),
                        new AdaptiveRatingRecordNameLengthRule(86400),
                        new AdaptiveRatingRecordCodePrefixRule("Q"),
                        new AdaptiveRatingRecordCodeLengthRule(255))));
    }
}
