package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyLiquidityThresholdCodePrefixRule(String prefix) implements LegacyLiquidityThresholdRule {
    @Override
    public List<String> check(LegacyLiquidityThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
