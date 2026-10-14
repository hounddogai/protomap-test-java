package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RenewalTierCodePrefixRule(String prefix) implements RenewalTierRule {
    @Override
    public List<String> check(RenewalTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
