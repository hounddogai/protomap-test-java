package com.acme.finance.cashmgmt.liquidity.estimate;

public record ScheduledLiquidityProfileDiscountOffsetAdjuster(
        double weight) implements ScheduledLiquidityProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(ScheduledLiquidityProfile item, double value) {
        return value + item.getDiscount() * weight;
    }
}
