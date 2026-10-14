package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolBudgetRegionLengthRule(int maxLength) implements TieredPoolBudgetRule {
    @Override
    public List<String> check(TieredPoolBudget item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
