package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public final class DistributionMappingRules {
    private DistributionMappingRules() {}

    public static DistributionMappingValidator defaultDistributionMappingValidator() {
        return new DistributionMappingValidator(
                new ArrayList<>(List.of(
                        new DistributionMappingPriorityRangeRule(1000, 86400),
                        new DistributionMappingCodePrefixRule("ACM"),
                        new DistributionMappingRequiredPhoneRule("distribution mapping needs a value"),
                        new DistributionMappingPhoneLengthRule(86400),
                        new DistributionMappingCodeLengthRule(255),
                        new DistributionMappingAllowedReviewerRule(new ArrayList<>(List.of("adaptive", "tiered"))))));
    }
}
