package com.acme.finance.cashmgmt.liquidity.mapping;

public record CapLiquidityMappingAdjuster(double cap) implements LiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityMapping item, double value) {
        return Math.min(value, cap);
    }
}
