package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineBudgetRequiredNameRule(String message) implements DefaultCreditLineBudgetRule {
    @Override
    public List<String> check(DefaultCreditLineBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
