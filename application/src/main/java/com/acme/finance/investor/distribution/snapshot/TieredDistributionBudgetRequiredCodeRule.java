package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredDistributionBudgetRequiredCodeRule(String message) implements TieredDistributionBudgetRule {
    @Override
    public List<String> check(TieredDistributionBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
