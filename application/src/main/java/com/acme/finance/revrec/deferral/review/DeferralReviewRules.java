package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public final class DeferralReviewRules {
    private DeferralReviewRules() {}

    public static DeferralReviewValidator defaultDeferralReviewValidator() {
        return new DeferralReviewValidator(
                new ArrayList<>(List.of(
                        new DeferralReviewNameLengthRule(1000),
                        new DeferralReviewRequiredChecksumRule("deferral review needs an entry"),
                        new DeferralReviewLimitRangeRule(120, 120))));
    }
}
