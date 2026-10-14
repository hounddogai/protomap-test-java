package com.acme.finance.cashmgmt.liquidity.milestone;

public record MinimumLiquidityMilestoneAdjuster(double minimum) implements LiquidityMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
