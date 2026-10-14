package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackExposureBudgetCodePrefixRule(String prefix) implements FallbackExposureBudgetRule {
    @Override
    public List<String> check(FallbackExposureBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
