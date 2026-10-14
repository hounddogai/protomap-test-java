package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationBudgetCodePrefixRule(String prefix) implements AmortizationBudgetRule {
    @Override
    public List<String> check(AmortizationBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
