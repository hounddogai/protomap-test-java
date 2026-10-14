package com.acme.finance.cashmgmt.liquidity.mapping;

public record MinimumCappedLiquidityAgreementAdjuster(double minimum) implements CappedLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedLiquidityAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
