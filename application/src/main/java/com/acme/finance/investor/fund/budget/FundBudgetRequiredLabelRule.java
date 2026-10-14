package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundBudgetRequiredLabelRule(String message) implements FundBudgetRule {
    @Override
    public List<String> check(FundBudget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
