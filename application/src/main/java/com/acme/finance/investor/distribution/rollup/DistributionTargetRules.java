package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public final class DistributionTargetRules {
    private DistributionTargetRules() {}

    public static DistributionTargetValidator defaultDistributionTargetValidator() {
        return new DistributionTargetValidator(
                new ArrayList<>(List.of(
                        new DistributionTargetRequiredCodeRule("distribution target needs a value"),
                        new DistributionTargetVisibleGuardRule(32),
                        new DistributionTargetSummaryLengthRule(3600))));
    }
}
