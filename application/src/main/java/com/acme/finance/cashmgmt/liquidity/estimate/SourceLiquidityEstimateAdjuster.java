package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.Map;

public record SourceLiquidityEstimateAdjuster(Map<String, Double> factors) implements LiquidityEstimateFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LiquidityEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
