package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLiquidityMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements LiquidityMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LiquidityMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
