package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultCreditLineBudgetCodePrefixRule(String prefix) implements DefaultCreditLineBudgetRule {
    @Override
    public List<String> check(DefaultCreditLineBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
