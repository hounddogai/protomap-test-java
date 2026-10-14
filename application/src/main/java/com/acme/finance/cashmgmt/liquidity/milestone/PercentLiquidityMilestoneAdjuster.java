package com.acme.finance.cashmgmt.liquidity.milestone;

public record PercentLiquidityMilestoneAdjuster(double percent) implements LiquidityMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
