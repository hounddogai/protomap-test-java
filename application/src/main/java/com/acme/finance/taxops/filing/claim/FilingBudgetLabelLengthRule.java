package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingBudgetLabelLengthRule(int maxLength) implements FilingBudgetRule {
    @Override
    public List<String> check(FilingBudget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
