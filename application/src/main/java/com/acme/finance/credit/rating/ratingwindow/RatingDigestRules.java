package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class RatingDigestRules {
    private RatingDigestRules() {}

    public static RatingDigestValidator defaultRatingDigestValidator() {
        return new RatingDigestValidator(
                new ArrayList<>(List.of(
                        new RatingDigestCodeLengthRule(1000),
                        new RatingDigestCodePrefixRule("REF"),
                        new RatingDigestArchivedGuardRule(4.1),
                        new RatingDigestRequiredFiscalPeriodRule("rating digest needs a value"),
                        new RatingDigestRequiredTitleRule("rating digest needs this field"),
                        new RatingDigestApprovalLimitRangeRule(6.6, 260.4))));
    }
}
