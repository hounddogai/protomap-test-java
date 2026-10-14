package com.acme.finance.credit.collateral.bundle;

public record PercentBatchedCollateralBundleAdjuster(double percent) implements BatchedCollateralBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCollateralBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
