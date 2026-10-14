package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPoolBudgetRequiredCodeRule(String message) implements PrimaryPoolBudgetRule {
    @Override
    public List<String> check(PrimaryPoolBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
