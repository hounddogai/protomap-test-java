package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record PercentGlobalLiquidityMappingAdjuster(double percent) implements GlobalLiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalLiquidityMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
