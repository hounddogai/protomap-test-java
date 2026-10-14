package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallBudgetEntityCodeLengthRule(int maxLength) implements AdaptiveCapitalCallBudgetRule {
    @Override
    public List<String> check(AdaptiveCapitalCallBudget item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
