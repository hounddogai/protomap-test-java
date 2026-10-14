package com.acme.finance.credit.limitbreach.preference;

public record MinimumRegionalLimitBreachSnapshotAdjuster(double minimum) implements RegionalLimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalLimitBreachSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
