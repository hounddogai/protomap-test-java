package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyAmortizationBudgetCodePrefixRule(String prefix) implements LegacyAmortizationBudgetRule {
    @Override
    public List<String> check(LegacyAmortizationBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
