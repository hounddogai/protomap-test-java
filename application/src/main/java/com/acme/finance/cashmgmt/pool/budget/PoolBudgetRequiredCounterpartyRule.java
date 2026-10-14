package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record PoolBudgetRequiredCounterpartyRule(String message) implements PoolBudgetRule {
    @Override
    public List<String> check(PoolBudget item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
