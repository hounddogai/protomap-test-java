package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record CapDefaultLiquidityMilestoneAdjuster(double cap) implements DefaultLiquidityMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultLiquidityMilestone item, double value) {
        return Math.min(value, cap);
    }
}
