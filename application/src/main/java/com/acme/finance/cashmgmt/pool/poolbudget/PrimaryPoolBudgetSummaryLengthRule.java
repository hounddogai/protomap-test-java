package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPoolBudgetSummaryLengthRule(int maxLength) implements PrimaryPoolBudgetRule {
    @Override
    public List<String> check(PrimaryPoolBudget item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
