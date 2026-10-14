package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallBundleCodePrefixRule(String prefix) implements CapitalCallBundleRule {
    @Override
    public List<String> check(CapitalCallBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
