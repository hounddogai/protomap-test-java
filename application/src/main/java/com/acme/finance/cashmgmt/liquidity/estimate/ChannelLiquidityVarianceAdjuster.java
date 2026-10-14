package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.Map;

public record ChannelLiquidityVarianceAdjuster(Map<String, Double> factors) implements LiquidityVarianceAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(LiquidityVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
