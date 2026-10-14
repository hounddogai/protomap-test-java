package com.acme.finance.credit.collateral.estimate;

public record MinimumTieredCollateralTargetAdjuster(double minimum) implements TieredCollateralTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredCollateralTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
