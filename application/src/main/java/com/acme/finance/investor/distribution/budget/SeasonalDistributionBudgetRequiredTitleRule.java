package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDistributionBudgetRequiredTitleRule(String message) implements SeasonalDistributionBudgetRule {
    @Override
    public List<String> check(SeasonalDistributionBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
