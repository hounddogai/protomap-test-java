package com.acme.finance.credit.collateral.estimate;

public record MinimumScheduledCollateralScoreAdjuster(double minimum) implements ScheduledCollateralScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledCollateralScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
