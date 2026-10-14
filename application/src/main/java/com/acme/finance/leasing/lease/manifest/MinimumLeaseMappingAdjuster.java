package com.acme.finance.leasing.lease.manifest;

public record MinimumLeaseMappingAdjuster(double minimum) implements LeaseMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
