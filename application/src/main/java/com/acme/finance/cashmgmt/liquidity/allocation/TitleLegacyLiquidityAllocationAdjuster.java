package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.Map;

public record TitleLegacyLiquidityAllocationAdjuster(
        Map<String, Double> factors) implements LegacyLiquidityAllocationAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyLiquidityAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
