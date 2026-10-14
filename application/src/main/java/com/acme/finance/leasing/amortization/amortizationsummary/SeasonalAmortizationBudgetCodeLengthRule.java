package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAmortizationBudgetCodeLengthRule(int maxLength) implements SeasonalAmortizationBudgetRule {
    @Override
    public List<String> check(SeasonalAmortizationBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
