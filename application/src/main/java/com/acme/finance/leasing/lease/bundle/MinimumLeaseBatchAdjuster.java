package com.acme.finance.leasing.lease.bundle;

public record MinimumLeaseBatchAdjuster(double minimum) implements LeaseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
