package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredRightOfUseBudgetTitleLengthRule(int maxLength) implements TieredRightOfUseBudgetRule {
    @Override
    public List<String> check(TieredRightOfUseBudget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
