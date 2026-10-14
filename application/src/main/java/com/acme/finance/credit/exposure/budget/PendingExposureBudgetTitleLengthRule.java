package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingExposureBudgetTitleLengthRule(int maxLength) implements PendingExposureBudgetRule {
    @Override
    public List<String> check(PendingExposureBudget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
