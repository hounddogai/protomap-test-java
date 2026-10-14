package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualLiquidityMetricCodePrefixRule(String prefix) implements ManualLiquidityMetricRule {
    @Override
    public List<String> check(ManualLiquidityMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
