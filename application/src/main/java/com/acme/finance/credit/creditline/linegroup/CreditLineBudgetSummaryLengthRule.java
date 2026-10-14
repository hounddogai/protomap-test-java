package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBudgetSummaryLengthRule(int maxLength) implements CreditLineBudgetRule {
    @Override
    public List<String> check(CreditLineBudget item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
