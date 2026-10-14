package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record LegacyLiquidityThresholdMinimumRangeRule(double min, double max) implements LegacyLiquidityThresholdRule {
    @Override
    public List<String> check(LegacyLiquidityThreshold item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
