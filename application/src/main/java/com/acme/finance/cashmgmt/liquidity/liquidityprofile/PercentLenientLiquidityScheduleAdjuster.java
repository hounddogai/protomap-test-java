package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public record PercentLenientLiquidityScheduleAdjuster(double percent) implements LenientLiquidityScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientLiquiditySchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
