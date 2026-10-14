package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public final class DefaultDistributionOverrideRules {
    private DefaultDistributionOverrideRules() {}

    public static DefaultDistributionOverrideValidator defaultDefaultDistributionOverrideValidator() {
        return new DefaultDistributionOverrideValidator(
                new ArrayList<>(List.of(
                        new DefaultDistributionOverrideSegmentLengthRule(255),
                        new DefaultDistributionOverrideMaximumRangeRule(9.4, 3629.9),
                        new DefaultDistributionOverrideRequiredSegmentRule("default distribution override needs this field"))));
    }
}
