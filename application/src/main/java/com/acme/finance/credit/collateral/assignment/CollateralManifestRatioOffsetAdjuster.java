package com.acme.finance.credit.collateral.assignment;

public record CollateralManifestRatioOffsetAdjuster(double weight) implements CollateralManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(CollateralManifest item, double value) {
        return value + item.getRatio() * weight;
    }
}
