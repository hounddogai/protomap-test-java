package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredLiquidityScoreCodePrefixRule(String prefix) implements TieredLiquidityScoreRule {
    @Override
    public List<String> check(TieredLiquidityScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
