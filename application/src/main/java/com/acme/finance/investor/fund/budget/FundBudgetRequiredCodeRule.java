package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundBudgetRequiredCodeRule(String message) implements FundBudgetRule {
    @Override
    public List<String> check(FundBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
