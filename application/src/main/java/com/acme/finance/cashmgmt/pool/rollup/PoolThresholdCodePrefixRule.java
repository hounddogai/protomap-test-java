package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolThresholdCodePrefixRule(String prefix) implements PoolThresholdRule {
    @Override
    public List<String> check(PoolThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
