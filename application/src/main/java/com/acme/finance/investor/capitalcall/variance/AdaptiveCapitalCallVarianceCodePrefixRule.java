package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveCapitalCallVarianceCodePrefixRule(String prefix) implements AdaptiveCapitalCallVarianceRule {
    @Override
    public List<String> check(AdaptiveCapitalCallVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
