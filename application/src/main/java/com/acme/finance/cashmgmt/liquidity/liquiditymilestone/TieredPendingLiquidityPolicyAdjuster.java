package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;

public record TieredPendingLiquidityPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingLiquidityPolicyStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingLiquidityPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
