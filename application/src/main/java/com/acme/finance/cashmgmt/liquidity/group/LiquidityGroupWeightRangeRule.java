package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record LiquidityGroupWeightRangeRule(double min, double max) implements LiquidityGroupRule {
    @Override
    public List<String> check(LiquidityGroup item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
