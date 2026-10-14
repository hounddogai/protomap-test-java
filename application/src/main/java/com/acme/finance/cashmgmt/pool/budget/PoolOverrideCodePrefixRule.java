package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolOverrideCodePrefixRule(String prefix) implements PoolOverrideRule {
    @Override
    public List<String> check(PoolOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
