package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public record LiquidityScoreSequenceRangeRule(int min, int max) implements LiquidityScoreRule {
    @Override
    public List<String> check(LiquidityScore item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
