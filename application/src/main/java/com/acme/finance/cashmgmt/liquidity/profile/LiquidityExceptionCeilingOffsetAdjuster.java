package com.acme.finance.cashmgmt.liquidity.profile;

public record LiquidityExceptionCeilingOffsetAdjuster(double weight) implements LiquidityExceptionFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(LiquidityException item, double value) {
        return value + item.getCeiling() * weight;
    }
}
