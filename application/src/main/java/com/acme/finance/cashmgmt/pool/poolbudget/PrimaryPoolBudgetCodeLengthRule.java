package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPoolBudgetCodeLengthRule(int maxLength) implements PrimaryPoolBudgetRule {
    @Override
    public List<String> check(PrimaryPoolBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
