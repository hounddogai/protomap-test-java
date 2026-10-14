package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public final class DeferralSegmentRules {
    private DeferralSegmentRules() {}

    public static DeferralSegmentValidator defaultDeferralSegmentValidator() {
        return new DeferralSegmentValidator(
                new ArrayList<>(List.of(
                        new DeferralSegmentLimitRangeRule(16, 1000),
                        new DeferralSegmentAllowedReviewerRule(new ArrayList<>()),
                        new DeferralSegmentCreatedAtRangeRule(64, 80),
                        new DeferralSegmentRequiredReviewerRule("deferral segment needs this field"),
                        new DeferralSegmentReviewerLengthRule(120))));
    }
}
