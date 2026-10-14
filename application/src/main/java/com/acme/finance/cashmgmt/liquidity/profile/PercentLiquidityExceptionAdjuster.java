package com.acme.finance.cashmgmt.liquidity.profile;

public record PercentLiquidityExceptionAdjuster(double percent) implements LiquidityExceptionFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
