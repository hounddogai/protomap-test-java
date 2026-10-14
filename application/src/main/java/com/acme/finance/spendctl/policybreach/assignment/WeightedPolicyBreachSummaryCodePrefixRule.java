package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPolicyBreachSummaryCodePrefixRule(String prefix) implements WeightedPolicyBreachSummaryRule {
    @Override
    public List<String> check(WeightedPolicyBreachSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
