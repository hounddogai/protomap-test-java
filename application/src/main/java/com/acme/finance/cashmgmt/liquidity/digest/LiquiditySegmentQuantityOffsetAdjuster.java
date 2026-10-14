package com.acme.finance.cashmgmt.liquidity.digest;

public record LiquiditySegmentQuantityOffsetAdjuster(double weight) implements LiquiditySegmentFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LiquiditySegment item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
