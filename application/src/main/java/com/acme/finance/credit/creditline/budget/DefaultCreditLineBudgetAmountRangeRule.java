package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineBudgetAmountRangeRule(double min, double max) implements DefaultCreditLineBudgetRule {
    @Override
    public List<String> check(DefaultCreditLineBudget item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
