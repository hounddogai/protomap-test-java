package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record MinimumGlobalLiquidityMappingAdjuster(double minimum) implements GlobalLiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalLiquidityMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
