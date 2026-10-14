package com.acme.finance.credit.limitbreach.snapshot;

public record MinimumLimitBreachSnapshotAdjuster(double minimum) implements LimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
