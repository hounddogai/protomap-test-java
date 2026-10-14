package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.Map;

public record LabelCappedLiquidityVarianceAdjuster(Map<String, Double> factors) implements CappedLiquidityVarianceStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedLiquidityVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
