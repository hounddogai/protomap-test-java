package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachWindowRules {
    private PolicyBreachWindowRules() {}

    public static PolicyBreachWindowValidator defaultPolicyBreachWindowValidator() {
        return new PolicyBreachWindowValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachWindowRequiredOwnerIdRule("policy breach window needs an entry"),
                        new PolicyBreachWindowRequiredTitleRule("policy breach window needs an entry"),
                        new PolicyBreachWindowAllowedChecksumRule(new ArrayList<>(List.of("global", "strict", "regional"))),
                        new PolicyBreachWindowOwnerIdLengthRule(1000),
                        new PolicyBreachWindowRequiredChecksumRule("policy breach window needs a value"))));
    }
}
