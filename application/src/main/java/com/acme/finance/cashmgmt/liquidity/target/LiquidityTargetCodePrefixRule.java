package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquidityTargetCodePrefixRule(String prefix) implements LiquidityTargetRule {
    @Override
    public List<String> check(LiquidityTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
