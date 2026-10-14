package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record CapPendingLiquidityPolicyAdjuster(double cap) implements PendingLiquidityPolicyStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingLiquidityPolicy item, double value) {
        return Math.min(value, cap);
    }
}
