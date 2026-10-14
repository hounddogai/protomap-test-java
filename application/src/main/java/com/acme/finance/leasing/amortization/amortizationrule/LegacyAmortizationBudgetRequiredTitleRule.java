package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationBudgetRequiredTitleRule(String message) implements LegacyAmortizationBudgetRule {
    @Override
    public List<String> check(LegacyAmortizationBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
