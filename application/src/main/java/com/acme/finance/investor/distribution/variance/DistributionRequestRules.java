package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public final class DistributionRequestRules {
    private DistributionRequestRules() {}

    public static DistributionRequestValidator defaultDistributionRequestValidator() {
        return new DistributionRequestValidator(
                new ArrayList<>(List.of(
                        new DistributionRequestAllowedCodeRule(new ArrayList<>()),
                        new DistributionRequestRequiredSegmentRule("distribution request needs an entry"),
                        new DistributionRequestCodeLengthRule(32),
                        new DistributionRequestTagsLimitRule(120, new ArrayList<>(List.of("manual", "adaptive", "strict"))))));
    }
}
