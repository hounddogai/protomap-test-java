package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackPoolEntryCodePrefixRule(String prefix) implements FallbackPoolEntryRule {
    @Override
    public List<String> check(FallbackPoolEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
