package com.acme.finance.leasing.lease.checkpoint;

public record MinimumLeaseWindowAdjuster(double minimum) implements LeaseWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
