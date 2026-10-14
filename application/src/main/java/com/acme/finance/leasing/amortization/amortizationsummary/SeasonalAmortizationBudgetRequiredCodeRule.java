package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAmortizationBudgetRequiredCodeRule(String message) implements SeasonalAmortizationBudgetRule {
    @Override
    public List<String> check(SeasonalAmortizationBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
