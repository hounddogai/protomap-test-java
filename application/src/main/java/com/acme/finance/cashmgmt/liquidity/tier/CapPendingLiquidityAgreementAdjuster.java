package com.acme.finance.cashmgmt.liquidity.tier;

public record CapPendingLiquidityAgreementAdjuster(double cap) implements PendingLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingLiquidityAgreement item, double value) {
        return Math.min(value, cap);
    }
}
