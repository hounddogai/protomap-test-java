package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquidityAllocationCodePrefixRule(String prefix) implements LiquidityAllocationRule {
    @Override
    public List<String> check(LiquidityAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
