package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolPolicyCodePrefixRule(String prefix) implements PoolPolicyRule {
    @Override
    public List<String> check(PoolPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
