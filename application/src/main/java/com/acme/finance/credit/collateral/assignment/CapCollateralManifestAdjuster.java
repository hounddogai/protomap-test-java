package com.acme.finance.credit.collateral.assignment;

public record CapCollateralManifestAdjuster(double cap) implements CollateralManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralManifest item, double value) {
        return Math.min(value, cap);
    }
}
