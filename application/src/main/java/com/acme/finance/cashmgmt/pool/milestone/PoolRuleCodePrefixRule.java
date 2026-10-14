package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolRuleCodePrefixRule(String prefix) implements PoolRuleRule {
    @Override
    public List<String> check(PoolRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
