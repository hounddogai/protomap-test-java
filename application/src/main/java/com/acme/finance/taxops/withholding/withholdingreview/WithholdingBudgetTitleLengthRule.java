package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public record WithholdingBudgetTitleLengthRule(int maxLength) implements WithholdingBudgetRule {
    @Override
    public List<String> check(WithholdingBudget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
