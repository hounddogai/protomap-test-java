package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public final class DistributionMilestoneRules {
    private DistributionMilestoneRules() {}

    public static DistributionMilestoneValidator defaultDistributionMilestoneValidator() {
        return new DistributionMilestoneValidator(
                new ArrayList<>(List.of(
                        new DistributionMilestoneVisibleGuardRule(32),
                        new DistributionMilestoneAllowedNameRule(new ArrayList<>()),
                        new DistributionMilestoneEntityCodeLengthRule(1000))));
    }
}
