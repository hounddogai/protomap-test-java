package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record BillingBudgetRequiredCodeRule(String message) implements BillingBudgetRule {
    @Override
    public List<String> check(BillingBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
