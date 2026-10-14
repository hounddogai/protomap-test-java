package com.acme.finance.cashmgmt.liquidity.group;

public record LiquidityGroupLimitOffsetAdjuster(double weight) implements LiquidityGroupModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(LiquidityGroup item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
