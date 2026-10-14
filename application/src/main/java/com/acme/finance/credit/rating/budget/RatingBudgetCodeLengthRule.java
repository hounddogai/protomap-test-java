package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record RatingBudgetCodeLengthRule(int maxLength) implements RatingBudgetRule {
    @Override
    public List<String> check(RatingBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
