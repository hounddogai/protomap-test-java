package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBudgetRequiredSummaryRule(String message) implements CreditLineBudgetRule {
    @Override
    public List<String> check(CreditLineBudget item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
