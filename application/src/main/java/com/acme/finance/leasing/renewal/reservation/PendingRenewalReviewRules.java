package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PendingRenewalReviewRules {
    private PendingRenewalReviewRules() {}

    public static PendingRenewalReviewValidator defaultPendingRenewalReviewValidator() {
        return new PendingRenewalReviewValidator(
                new ArrayList<>(List.of(
                        new PendingRenewalReviewInterestRateRangeRule(8.8, 552.6),
                        new PendingRenewalReviewAllowedReviewerRule(new ArrayList<>(List.of("default"))),
                        new PendingRenewalReviewRequiredNameRule("pending renewal review needs an entry"))));
    }
}
