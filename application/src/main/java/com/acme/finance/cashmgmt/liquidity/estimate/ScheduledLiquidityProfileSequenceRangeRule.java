package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLiquidityProfileSequenceRangeRule(int min, int max) implements ScheduledLiquidityProfileRule {
    @Override
    public List<String> check(ScheduledLiquidityProfile item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
