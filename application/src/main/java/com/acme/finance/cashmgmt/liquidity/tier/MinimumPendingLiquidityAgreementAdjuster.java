package com.acme.finance.cashmgmt.liquidity.tier;

public record MinimumPendingLiquidityAgreementAdjuster(double minimum) implements PendingLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingLiquidityAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
