package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquiditySummaryCodePrefixRule(String prefix) implements LiquiditySummaryRule {
    @Override
    public List<String> check(LiquiditySummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
