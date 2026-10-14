package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallTierCodePrefixRule(String prefix) implements CapitalCallTierRule {
    @Override
    public List<String> check(CapitalCallTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
