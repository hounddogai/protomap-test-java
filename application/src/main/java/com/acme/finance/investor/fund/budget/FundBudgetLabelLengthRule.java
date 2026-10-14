package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundBudgetLabelLengthRule(int maxLength) implements FundBudgetRule {
    @Override
    public List<String> check(FundBudget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
