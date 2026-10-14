package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingBudgetRequiredCodeRule(String message) implements RegionalBillingBudgetRule {
    @Override
    public List<String> check(RegionalBillingBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
