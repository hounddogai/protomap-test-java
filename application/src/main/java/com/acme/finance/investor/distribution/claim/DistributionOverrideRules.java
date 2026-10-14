package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public final class DistributionOverrideRules {
    private DistributionOverrideRules() {}

    public static DistributionOverrideValidator defaultDistributionOverrideValidator() {
        return new DistributionOverrideValidator(
                new ArrayList<>(List.of(
                        new DistributionOverrideChannelLengthRule(80),
                        new DistributionOverrideRequiredChannelRule("distribution override needs a value"),
                        new DistributionOverrideRequiredTimezoneRule("distribution override needs a value"),
                        new DistributionOverrideCodeLengthRule(80))));
    }
}
