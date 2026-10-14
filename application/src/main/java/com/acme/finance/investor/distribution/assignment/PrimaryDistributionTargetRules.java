package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDistributionTargetRules {
    private PrimaryDistributionTargetRules() {}

    public static PrimaryDistributionTargetValidator defaultPrimaryDistributionTargetValidator() {
        return new PrimaryDistributionTargetValidator(
                new ArrayList<>(List.of(
                        new PrimaryDistributionTargetRequiredCodeRule("primary distribution target needs an entry"),
                        new PrimaryDistributionTargetMarginRangeRule(1.7, 581.0),
                        new PrimaryDistributionTargetLabelLengthRule(1000),
                        new PrimaryDistributionTargetRequiredUnitRule("primary distribution target needs an entry"),
                        new PrimaryDistributionTargetAllowedSourceRule(new ArrayList<>(List.of("rolling", "weighted"))),
                        new PrimaryDistributionTargetCounterpartyLengthRule(120))));
    }
}
