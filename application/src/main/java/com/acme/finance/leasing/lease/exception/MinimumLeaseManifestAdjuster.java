package com.acme.finance.leasing.lease.exception;

public record MinimumLeaseManifestAdjuster(double minimum) implements LeaseManifestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
