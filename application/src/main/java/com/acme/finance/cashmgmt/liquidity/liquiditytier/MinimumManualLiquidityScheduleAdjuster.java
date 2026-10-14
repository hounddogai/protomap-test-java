package com.acme.finance.cashmgmt.liquidity.liquiditytier;

public record MinimumManualLiquidityScheduleAdjuster(double minimum) implements ManualLiquidityScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualLiquiditySchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
