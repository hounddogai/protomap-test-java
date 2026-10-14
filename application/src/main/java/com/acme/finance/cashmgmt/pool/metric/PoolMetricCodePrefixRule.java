package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolMetricCodePrefixRule(String prefix) implements PoolMetricRule {
    @Override
    public List<String> check(PoolMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
