package com.acme.finance.leasing.lease.recorditem;

public record MinimumPendingLeaseRecordAdjuster(double minimum) implements PendingLeaseRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingLeaseRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
