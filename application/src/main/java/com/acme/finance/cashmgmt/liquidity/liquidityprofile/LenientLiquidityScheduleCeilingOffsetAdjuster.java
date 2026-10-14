package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public record LenientLiquidityScheduleCeilingOffsetAdjuster(double weight) implements LenientLiquidityScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(LenientLiquiditySchedule item, double value) {
        return value + item.getCeiling() * weight;
    }
}
