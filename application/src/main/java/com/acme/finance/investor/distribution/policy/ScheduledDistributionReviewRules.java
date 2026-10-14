package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledDistributionReviewRules {
    private ScheduledDistributionReviewRules() {}

    public static ScheduledDistributionReviewValidator defaultScheduledDistributionReviewValidator() {
        return new ScheduledDistributionReviewValidator(
                new ArrayList<>(List.of(
                        new ScheduledDistributionReviewRequiredGlAccountRule("scheduled distribution review needs an entry"),
                        new ScheduledDistributionReviewExposureRangeRule(1.7, 3583.5),
                        new ScheduledDistributionReviewGlAccountLengthRule(255),
                        new ScheduledDistributionReviewPhoneLengthRule(1000),
                        new ScheduledDistributionReviewCodePrefixRule("ACM"),
                        new ScheduledDistributionReviewNameLengthRule(64))));
    }
}
