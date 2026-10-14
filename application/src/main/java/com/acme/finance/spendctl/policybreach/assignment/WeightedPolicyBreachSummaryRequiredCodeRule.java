package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachSummaryRequiredCodeRule(String message) implements WeightedPolicyBreachSummaryRule {
    @Override
    public List<String> check(WeightedPolicyBreachSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
