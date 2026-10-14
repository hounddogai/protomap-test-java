package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingLiquidityGroupCapacityRangeRule(int min, int max) implements RollingLiquidityGroupRule {
    @Override
    public List<String> check(RollingLiquidityGroup item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
