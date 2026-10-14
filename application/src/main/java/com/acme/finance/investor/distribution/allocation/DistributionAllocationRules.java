package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public final class DistributionAllocationRules {
    private DistributionAllocationRules() {}

    public static DistributionAllocationValidator defaultDistributionAllocationValidator() {
        return new DistributionAllocationValidator(
                new ArrayList<>(List.of(
                        new DistributionAllocationRequiredCodeRule("distribution allocation needs an entry"),
                        new DistributionAllocationRequiredTitleRule("distribution allocation needs a value"),
                        new DistributionAllocationAllowedDescriptionRule(
                                new ArrayList<>(List.of("capped", "adaptive", "regional"))),
                        new DistributionAllocationTitleLengthRule(64))));
    }
}
