package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record MinimumPendingLiquidityPolicyAdjuster(double minimum) implements PendingLiquidityPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingLiquidityPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
