package com.acme.finance.credit.collateral.baseline;

public record MinimumCollateralCycleAdjuster(double minimum) implements CollateralCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
