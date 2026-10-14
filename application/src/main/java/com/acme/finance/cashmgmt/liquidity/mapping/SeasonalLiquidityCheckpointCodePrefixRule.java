package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalLiquidityCheckpointCodePrefixRule(String prefix) implements SeasonalLiquidityCheckpointRule {
    @Override
    public List<String> check(SeasonalLiquidityCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
