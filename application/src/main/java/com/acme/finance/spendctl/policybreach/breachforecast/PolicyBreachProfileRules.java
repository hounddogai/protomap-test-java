package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachProfileRules {
    private PolicyBreachProfileRules() {}

    public static PolicyBreachProfileValidator defaultPolicyBreachProfileValidator() {
        return new PolicyBreachProfileValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachProfileLocaleLengthRule(16),
                        new PolicyBreachProfileRequiredTitleRule("policy breach profile needs a value"),
                        new PolicyBreachProfileAllowedLocaleRule(new ArrayList<>()),
                        new PolicyBreachProfileValueDateRangeRule(16, 86400))));
    }
}
