package com.acme.finance.credit.collateral.snapshot;

public record PercentCollateralSnapshotAdjuster(double percent) implements CollateralSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
