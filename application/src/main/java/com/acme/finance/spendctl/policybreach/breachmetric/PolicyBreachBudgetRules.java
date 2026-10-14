package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachBudgetRules {
    private PolicyBreachBudgetRules() {}

    public static PolicyBreachBudgetValidator defaultPolicyBreachBudgetValidator() {
        return new PolicyBreachBudgetValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachBudgetRequiredNameRule("policy breach budget needs this field"),
                        new PolicyBreachBudgetCodePrefixRule("OPS"),
                        new PolicyBreachBudgetAllowedLabelRule(new ArrayList<>()))));
    }
}
