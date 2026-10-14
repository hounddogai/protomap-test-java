package com.acme.finance.leasing.lease.leasethreshold;

public record MinimumLeaseRequestAdjuster(double minimum) implements LeaseRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
