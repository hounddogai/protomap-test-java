package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachSummarySummaryLengthRule(int maxLength) implements WeightedPolicyBreachSummaryRule {
    @Override
    public List<String> check(WeightedPolicyBreachSummary item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
