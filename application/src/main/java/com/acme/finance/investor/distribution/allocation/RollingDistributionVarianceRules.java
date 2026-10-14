package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RollingDistributionVarianceRules {
    private RollingDistributionVarianceRules() {}

    public static RollingDistributionVarianceValidator defaultRollingDistributionVarianceValidator() {
        return new RollingDistributionVarianceValidator(
                new ArrayList<>(List.of(
                        new RollingDistributionVarianceCodePrefixRule("Q"),
                        new RollingDistributionVarianceAllowedNotesRule(new ArrayList<>()),
                        new RollingDistributionVarianceRequiredLabelRule("rolling distribution variance needs an entry"),
                        new RollingDistributionVarianceRatioRangeRule(0.2, 866.9),
                        new RollingDistributionVarianceLabelLengthRule(1000))));
    }
}
