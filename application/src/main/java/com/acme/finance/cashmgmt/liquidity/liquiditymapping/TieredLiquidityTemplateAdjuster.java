package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;

public record TieredLiquidityTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LiquidityTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LiquidityTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
