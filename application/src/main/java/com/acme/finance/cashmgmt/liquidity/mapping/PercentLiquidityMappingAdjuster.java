package com.acme.finance.cashmgmt.liquidity.mapping;

public record PercentLiquidityMappingAdjuster(double percent) implements LiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
