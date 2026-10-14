package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachRuleRules {
    private PolicyBreachRuleRules() {}

    public static PolicyBreachRuleValidator defaultPolicyBreachRuleValidator() {
        return new PolicyBreachRuleValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachRuleSourceLengthRule(64),
                        new PolicyBreachRuleCodeLengthRule(16),
                        new PolicyBreachRuleAllowedNameRule(new ArrayList<>(List.of("default", "rolling", "capped"))),
                        new PolicyBreachRuleRequiredNameRule("policy breach rule needs an entry"))));
    }
}
