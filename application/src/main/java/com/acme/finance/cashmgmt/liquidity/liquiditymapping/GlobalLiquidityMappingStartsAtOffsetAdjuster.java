package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record GlobalLiquidityMappingStartsAtOffsetAdjuster(double weight) implements GlobalLiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(GlobalLiquidityMapping item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
