package com.acme.finance.credit.collateral.target;

public record MinimumPrimaryCollateralTargetAdjuster(double minimum) implements PrimaryCollateralTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryCollateralTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
