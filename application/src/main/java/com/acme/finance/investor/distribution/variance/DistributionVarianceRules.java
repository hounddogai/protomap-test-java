package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public final class DistributionVarianceRules {
    private DistributionVarianceRules() {}

    public static DistributionVarianceValidator defaultDistributionVarianceValidator() {
        return new DistributionVarianceValidator(
                new ArrayList<>(List.of(
                        new DistributionVarianceAllowedNameRule(new ArrayList<>()),
                        new DistributionVarianceGlAccountLengthRule(32),
                        new DistributionVarianceCodePrefixRule("OPS"),
                        new DistributionVarianceUpdatedAtRangeRule(64, 86400))));
    }
}
