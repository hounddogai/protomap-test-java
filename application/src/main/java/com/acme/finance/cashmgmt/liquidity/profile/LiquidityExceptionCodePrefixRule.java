package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquidityExceptionCodePrefixRule(String prefix) implements LiquidityExceptionRule {
    @Override
    public List<String> check(LiquidityException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
