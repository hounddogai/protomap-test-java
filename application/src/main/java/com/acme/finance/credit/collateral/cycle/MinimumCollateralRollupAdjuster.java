package com.acme.finance.credit.collateral.cycle;

public record MinimumCollateralRollupAdjuster(double minimum) implements CollateralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
