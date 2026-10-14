package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public final class StrictDistributionReviewRules {
    private StrictDistributionReviewRules() {}

    public static StrictDistributionReviewValidator defaultStrictDistributionReviewValidator() {
        return new StrictDistributionReviewValidator(
                new ArrayList<>(List.of(
                        new StrictDistributionReviewRequiredCodeRule("strict distribution review needs an entry"),
                        new StrictDistributionReviewChecksumLengthRule(86400),
                        new StrictDistributionReviewRequiredChecksumRule("strict distribution review needs this field"),
                        new StrictDistributionReviewLabelLengthRule(86400),
                        new StrictDistributionReviewVersionRangeRule(16, 32))));
    }
}
