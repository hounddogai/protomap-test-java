package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;

public record TieredLegacyLiquidityAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyLiquidityAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyLiquidityAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
