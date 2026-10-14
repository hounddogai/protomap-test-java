package com.acme.finance.cashmgmt.liquidity.request;

public record MinimumLiquidityRequestAdjuster(double minimum) implements LiquidityRequestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
