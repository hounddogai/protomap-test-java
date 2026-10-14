package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachAssignmentCodeLengthRule(
        int maxLength) implements WeightedPolicyBreachAssignmentRule {
    @Override
    public List<String> check(WeightedPolicyBreachAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
