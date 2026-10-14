package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;

public record TieredLiquidityEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LiquidityEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LiquidityEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
