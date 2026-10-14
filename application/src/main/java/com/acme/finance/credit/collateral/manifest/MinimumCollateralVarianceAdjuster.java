package com.acme.finance.credit.collateral.manifest;

public record MinimumCollateralVarianceAdjuster(double minimum) implements CollateralVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
