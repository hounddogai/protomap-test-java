package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingExposureBudgetCodePrefixRule(String prefix) implements PendingExposureBudgetRule {
    @Override
    public List<String> check(PendingExposureBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
