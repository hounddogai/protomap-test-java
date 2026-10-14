package com.acme.finance.credit.collateral.collateralbundle;

public record PercentGlobalCollateralBundleAdjuster(double percent) implements GlobalCollateralBundleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalCollateralBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
