package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedExposureBudgetCodePrefixRule(String prefix) implements CappedExposureBudgetRule {
    @Override
    public List<String> check(CappedExposureBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
