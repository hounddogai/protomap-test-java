package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;

public record TieredDefaultLiquidityMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultLiquidityMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultLiquidityMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
