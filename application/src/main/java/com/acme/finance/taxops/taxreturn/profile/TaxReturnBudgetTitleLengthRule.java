package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBudgetTitleLengthRule(int maxLength) implements TaxReturnBudgetRule {
    @Override
    public List<String> check(TaxReturnBudget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
