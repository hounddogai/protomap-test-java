package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public record LiquidityTargetSegmentLengthRule(int maxLength) implements LiquidityTargetRule {
    @Override
    public List<String> check(LiquidityTarget item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
