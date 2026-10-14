package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LiquidityReviewCodePrefixRule(String prefix) implements LiquidityReviewRule {
    @Override
    public List<String> check(LiquidityReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
