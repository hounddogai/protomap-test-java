package com.acme.finance.cashmgmt.liquidity.liquiditytier;

public record CapManualLiquidityScheduleAdjuster(double cap) implements ManualLiquidityScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualLiquiditySchedule item, double value) {
        return Math.min(value, cap);
    }
}
