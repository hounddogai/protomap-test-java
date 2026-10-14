package com.acme.finance.cashmgmt.liquidity.mapping;

public record CappedLiquidityAgreementMaximumOffsetAdjuster(double weight) implements CappedLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(CappedLiquidityAgreement item, double value) {
        return value + item.getMaximum() * weight;
    }
}
