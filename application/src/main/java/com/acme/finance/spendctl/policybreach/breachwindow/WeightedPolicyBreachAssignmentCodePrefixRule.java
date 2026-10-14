package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPolicyBreachAssignmentCodePrefixRule(
        String prefix) implements WeightedPolicyBreachAssignmentRule {
    @Override
    public List<String> check(WeightedPolicyBreachAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
