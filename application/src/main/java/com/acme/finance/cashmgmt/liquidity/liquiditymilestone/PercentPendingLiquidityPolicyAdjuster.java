package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record PercentPendingLiquidityPolicyAdjuster(double percent) implements PendingLiquidityPolicyStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingLiquidityPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
