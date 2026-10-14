package com.acme.finance.cashmgmt.liquidity.estimate;

public record MinimumScheduledLiquidityProfileAdjuster(double minimum) implements ScheduledLiquidityProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledLiquidityProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
