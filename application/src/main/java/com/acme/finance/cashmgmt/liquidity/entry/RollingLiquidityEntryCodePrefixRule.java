package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingLiquidityEntryCodePrefixRule(String prefix) implements RollingLiquidityEntryRule {
    @Override
    public List<String> check(RollingLiquidityEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
