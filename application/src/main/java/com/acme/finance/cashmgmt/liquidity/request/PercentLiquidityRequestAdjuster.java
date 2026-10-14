package com.acme.finance.cashmgmt.liquidity.request;

public record PercentLiquidityRequestAdjuster(double percent) implements LiquidityRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
