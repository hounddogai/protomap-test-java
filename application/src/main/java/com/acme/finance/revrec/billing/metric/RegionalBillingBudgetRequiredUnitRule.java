package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingBudgetRequiredUnitRule(String message) implements RegionalBillingBudgetRule {
    @Override
    public List<String> check(RegionalBillingBudget item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
