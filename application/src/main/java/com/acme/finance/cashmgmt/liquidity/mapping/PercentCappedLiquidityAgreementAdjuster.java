package com.acme.finance.cashmgmt.liquidity.mapping;

public record PercentCappedLiquidityAgreementAdjuster(double percent) implements CappedLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedLiquidityAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
