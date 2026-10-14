package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityMetricAdjuster(double step) implements LiquidityMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
