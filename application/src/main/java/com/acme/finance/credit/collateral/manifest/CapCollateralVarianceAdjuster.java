package com.acme.finance.credit.collateral.manifest;

public record CapCollateralVarianceAdjuster(double cap) implements CollateralVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralVariance item, double value) {
        return Math.min(value, cap);
    }
}
