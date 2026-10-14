package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public final class DistributionProfileRules {
    private DistributionProfileRules() {}

    public static DistributionProfileValidator defaultDistributionProfileValidator() {
        return new DistributionProfileValidator(
                new ArrayList<>(List.of(
                        new DistributionProfileRequiredCurrencyRule("distribution profile needs this field"),
                        new DistributionProfileRequiredLabelRule("distribution profile needs this field"),
                        new DistributionProfileAllowedNotesRule(new ArrayList<>()))));
    }
}
