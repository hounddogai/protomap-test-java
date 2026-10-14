package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public final class DistributionReviewRules {
    private DistributionReviewRules() {}

    public static DistributionReviewValidator defaultDistributionReviewValidator() {
        return new DistributionReviewValidator(
                new ArrayList<>(List.of(
                        new DistributionReviewRevisionRangeRule(80, 120),
                        new DistributionReviewCodeLengthRule(80),
                        new DistributionReviewRequiredTitleRule("distribution review needs this field"))));
    }
}
