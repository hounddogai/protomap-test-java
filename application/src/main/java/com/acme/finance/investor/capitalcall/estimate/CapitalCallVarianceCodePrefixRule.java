package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallVarianceCodePrefixRule(String prefix) implements CapitalCallVarianceRule {
    @Override
    public List<String> check(CapitalCallVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
