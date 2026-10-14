package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolBudgetRequiredRegionRule(String message) implements TieredPoolBudgetRule {
    @Override
    public List<String> check(TieredPoolBudget item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
