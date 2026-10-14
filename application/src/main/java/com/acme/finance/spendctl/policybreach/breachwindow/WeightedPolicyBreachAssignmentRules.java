package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachAssignmentRules {
    private WeightedPolicyBreachAssignmentRules() {}

    public static WeightedPolicyBreachAssignmentValidator defaultWeightedPolicyBreachAssignmentValidator() {
        return new WeightedPolicyBreachAssignmentValidator(
                new ArrayList<>(List.of(
                        new WeightedPolicyBreachAssignmentRequiredCodeRule("weighted policy breach assignment needs an entry"),
                        new WeightedPolicyBreachAssignmentCodePrefixRule("ACM"),
                        new WeightedPolicyBreachAssignmentLabelLengthRule(64),
                        new WeightedPolicyBreachAssignmentCodeLengthRule(3600))));
    }
}
