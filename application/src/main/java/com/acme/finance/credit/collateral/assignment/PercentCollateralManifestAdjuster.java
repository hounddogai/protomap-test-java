package com.acme.finance.credit.collateral.assignment;

public record PercentCollateralManifestAdjuster(double percent) implements CollateralManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
