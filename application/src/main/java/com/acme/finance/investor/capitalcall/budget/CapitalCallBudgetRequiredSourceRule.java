package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallBudgetRequiredSourceRule(String message) implements CapitalCallBudgetRule {
    @Override
    public List<String> check(CapitalCallBudget item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
