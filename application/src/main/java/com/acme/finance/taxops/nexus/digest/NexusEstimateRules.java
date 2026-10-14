package com.acme.finance.taxops.nexus.digest;

import java.util.ArrayList;
import java.util.List;

public final class NexusEstimateRules {
    private NexusEstimateRules() {}

    public static NexusEstimateValidator defaultNexusEstimateValidator() {
        return new NexusEstimateValidator(
                new ArrayList<>(List.of(
                        new NexusEstimateRequiredReviewerRule("nexus estimate needs an entry"),
                        new NexusEstimateCategoryLengthRule(16),
                        new NexusEstimateReviewerLengthRule(16),
                        new NexusEstimateVersionRangeRule(80, 120))));
    }
}
