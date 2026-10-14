package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record RenewalBudgetTitleLengthRule(int maxLength) implements RenewalBudgetRule {
    @Override
    public List<String> check(RenewalBudget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
