package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityRequestAdjuster(double step) implements LiquidityRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
