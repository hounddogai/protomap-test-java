package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalLiquidityMetricCodePrefixRule(String prefix) implements SeasonalLiquidityMetricRule {
    @Override
    public List<String> check(SeasonalLiquidityMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
