package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledLiquidityRollupCodePrefixRule(String prefix) implements ScheduledLiquidityRollupRule {
    @Override
    public List<String> check(ScheduledLiquidityRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
