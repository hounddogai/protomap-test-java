package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquidityMetricCodePrefixRule(String prefix) implements LiquidityMetricRule {
    @Override
    public List<String> check(LiquidityMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
