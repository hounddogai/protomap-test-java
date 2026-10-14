package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record LiquiditySegmentRequiredNameRule(String message) implements LiquiditySegmentRule {
    @Override
    public List<String> check(LiquiditySegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
