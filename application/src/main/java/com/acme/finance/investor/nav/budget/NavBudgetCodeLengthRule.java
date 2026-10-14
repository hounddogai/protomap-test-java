package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavBudgetCodeLengthRule(int maxLength) implements NavBudgetRule {
    @Override
    public List<String> check(NavBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
