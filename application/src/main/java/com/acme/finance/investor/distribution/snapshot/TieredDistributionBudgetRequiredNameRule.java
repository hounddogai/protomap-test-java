package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredDistributionBudgetRequiredNameRule(String message) implements TieredDistributionBudgetRule {
    @Override
    public List<String> check(TieredDistributionBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
