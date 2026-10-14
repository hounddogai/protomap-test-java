package com.acme.finance.credit.collateral.batch;

public record RollingCollateralBatchInterestRateOffsetAdjuster(
        double weight) implements RollingCollateralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(RollingCollateralBatch item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
