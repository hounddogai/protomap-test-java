package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public record LeaseBudgetRequiredTitleRule(String message) implements LeaseBudgetRule {
    @Override
    public List<String> check(LeaseBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
