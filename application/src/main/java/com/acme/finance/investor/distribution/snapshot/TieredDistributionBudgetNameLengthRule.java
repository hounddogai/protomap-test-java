package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredDistributionBudgetNameLengthRule(int maxLength) implements TieredDistributionBudgetRule {
    @Override
    public List<String> check(TieredDistributionBudget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
