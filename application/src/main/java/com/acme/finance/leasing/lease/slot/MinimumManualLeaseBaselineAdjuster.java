package com.acme.finance.leasing.lease.slot;

public record MinimumManualLeaseBaselineAdjuster(double minimum) implements ManualLeaseBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualLeaseBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
