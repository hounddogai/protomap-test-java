package com.acme.finance.cashmgmt.liquidity.request;

import java.util.List;

public record TieredLiquidityMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LiquidityMetricModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LiquidityMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
