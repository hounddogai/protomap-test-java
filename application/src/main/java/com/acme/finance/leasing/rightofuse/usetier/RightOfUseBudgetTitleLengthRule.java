package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBudgetTitleLengthRule(int maxLength) implements RightOfUseBudgetRule {
    @Override
    public List<String> check(RightOfUseBudget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
