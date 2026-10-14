package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultFilingVarianceCodePrefixRule(String prefix) implements DefaultFilingVarianceRule {
    @Override
    public List<String> check(DefaultFilingVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
