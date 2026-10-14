package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolSnapshotCodePrefixRule(String prefix) implements PoolSnapshotRule {
    @Override
    public List<String> check(PoolSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
