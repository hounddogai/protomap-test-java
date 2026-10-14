package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingBudgetTaxRateRangeRule(double min, double max) implements FilingBudgetRule {
    @Override
    public List<String> check(FilingBudget item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
