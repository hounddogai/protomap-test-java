package com.acme.finance.credit.collateral.snapshot;

public record CapCollateralSnapshotAdjuster(double cap) implements CollateralSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
