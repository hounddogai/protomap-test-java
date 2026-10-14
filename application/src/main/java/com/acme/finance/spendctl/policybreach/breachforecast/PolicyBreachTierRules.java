package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachTierRules {
    private PolicyBreachTierRules() {}

    public static PolicyBreachTierValidator defaultPolicyBreachTierValidator() {
        return new PolicyBreachTierValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachTierCodeLengthRule(86400),
                        new PolicyBreachTierCodePrefixRule("REF"),
                        new PolicyBreachTierDurationMinutesRangeRule(64, 1000),
                        new PolicyBreachTierQuantityRangeRule(80, 3600))));
    }
}
