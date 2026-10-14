package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRenewalOverrideRules {
    private WeightedRenewalOverrideRules() {}

    public static WeightedRenewalOverrideValidator defaultWeightedRenewalOverrideValidator() {
        return new WeightedRenewalOverrideValidator(
                new ArrayList<>(List.of(
                        new WeightedRenewalOverrideRequiredGlAccountRule("weighted renewal override needs a value"),
                        new WeightedRenewalOverrideRequiredCodeRule("weighted renewal override needs a value"),
                        new WeightedRenewalOverrideRequiredNameRule("weighted renewal override needs a value"),
                        new WeightedRenewalOverrideAllowedGlAccountRule(new ArrayList<>()),
                        new WeightedRenewalOverrideGlAccountLengthRule(80),
                        new WeightedRenewalOverrideRequiredOwnerIdRule("weighted renewal override needs this field"))));
    }
}
