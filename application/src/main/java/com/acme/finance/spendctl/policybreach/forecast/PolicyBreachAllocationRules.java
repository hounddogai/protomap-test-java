package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachAllocationRules {
    private PolicyBreachAllocationRules() {}

    public static PolicyBreachAllocationValidator defaultPolicyBreachAllocationValidator() {
        return new PolicyBreachAllocationValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachAllocationRequiredCodeRule("policy breach allocation needs a value"),
                        new PolicyBreachAllocationCodePrefixRule("X"),
                        new PolicyBreachAllocationMarginRangeRule(4.8, 1297.9),
                        new PolicyBreachAllocationAllowedCodeRule(new ArrayList<>()),
                        new PolicyBreachAllocationRequiredChecksumRule("policy breach allocation needs a value"),
                        new PolicyBreachAllocationTitleLengthRule(80))));
    }
}
