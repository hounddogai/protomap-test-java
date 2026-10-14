package com.acme.finance.leasing.lease.baseline;

public record MinimumLeaseBaselineAdjuster(double minimum) implements LeaseBaselineFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
