package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachAssignmentRequiredCodeRule(
        String message) implements WeightedPolicyBreachAssignmentRule {
    @Override
    public List<String> check(WeightedPolicyBreachAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
