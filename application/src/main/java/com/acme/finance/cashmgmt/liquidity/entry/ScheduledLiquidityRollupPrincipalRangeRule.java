package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLiquidityRollupPrincipalRangeRule(
        double min,
        double max) implements ScheduledLiquidityRollupRule {
    @Override
    public List<String> check(ScheduledLiquidityRollup item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
