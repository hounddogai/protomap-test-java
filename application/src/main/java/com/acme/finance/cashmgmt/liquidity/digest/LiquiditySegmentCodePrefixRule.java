package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquiditySegmentCodePrefixRule(String prefix) implements LiquiditySegmentRule {
    @Override
    public List<String> check(LiquiditySegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
