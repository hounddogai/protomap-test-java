package com.acme.finance.credit.collateral.recorditem;

public record MinimumCollateralThresholdAdjuster(double minimum) implements CollateralThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
