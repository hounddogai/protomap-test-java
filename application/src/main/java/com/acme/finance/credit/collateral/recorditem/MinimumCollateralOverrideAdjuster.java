package com.acme.finance.credit.collateral.recorditem;

public record MinimumCollateralOverrideAdjuster(double minimum) implements CollateralOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
