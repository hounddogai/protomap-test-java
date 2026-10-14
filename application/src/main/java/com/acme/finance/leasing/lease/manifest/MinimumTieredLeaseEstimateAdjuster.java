package com.acme.finance.leasing.lease.manifest;

public record MinimumTieredLeaseEstimateAdjuster(double minimum) implements TieredLeaseEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredLeaseEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
