package com.acme.finance.credit.collateral.target;

public record PercentCollateralBatchAdjuster(double percent) implements CollateralBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
