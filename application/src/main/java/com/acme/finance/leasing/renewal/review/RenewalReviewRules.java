package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public final class RenewalReviewRules {
    private RenewalReviewRules() {}

    public static RenewalReviewValidator defaultRenewalReviewValidator() {
        return new RenewalReviewValidator(
                new ArrayList<>(List.of(
                        new RenewalReviewRevisionRangeRule(1000, 86400),
                        new RenewalReviewAmountRangeRule(3.2, 2134.8),
                        new RenewalReviewRequiredNameRule("renewal review needs this field"),
                        new RenewalReviewRequiredNotesRule("renewal review needs this field"),
                        new RenewalReviewNotesLengthRule(80),
                        new RenewalReviewNameLengthRule(80))));
    }
}
