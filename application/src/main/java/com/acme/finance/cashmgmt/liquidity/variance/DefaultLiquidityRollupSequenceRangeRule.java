package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record DefaultLiquidityRollupSequenceRangeRule(int min, int max) implements DefaultLiquidityRollupRule {
    @Override
    public List<String> check(DefaultLiquidityRollup item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
