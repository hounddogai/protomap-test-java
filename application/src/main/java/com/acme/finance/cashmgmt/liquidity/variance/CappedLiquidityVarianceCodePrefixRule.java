package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedLiquidityVarianceCodePrefixRule(String prefix) implements CappedLiquidityVarianceRule {
    @Override
    public List<String> check(CappedLiquidityVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
