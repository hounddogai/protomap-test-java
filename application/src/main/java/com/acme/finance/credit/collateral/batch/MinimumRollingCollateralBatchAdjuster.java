package com.acme.finance.credit.collateral.batch;

public record MinimumRollingCollateralBatchAdjuster(double minimum) implements RollingCollateralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingCollateralBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
