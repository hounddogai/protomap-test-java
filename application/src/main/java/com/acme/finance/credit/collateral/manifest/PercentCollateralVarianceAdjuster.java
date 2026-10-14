package com.acme.finance.credit.collateral.manifest;

public record PercentCollateralVarianceAdjuster(double percent) implements CollateralVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
