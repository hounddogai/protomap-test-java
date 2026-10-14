package com.acme.finance.credit.collateral.collateralbundle;

public record CapGlobalCollateralBundleAdjuster(double cap) implements GlobalCollateralBundleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalCollateralBundle item, double value) {
        return Math.min(value, cap);
    }
}
