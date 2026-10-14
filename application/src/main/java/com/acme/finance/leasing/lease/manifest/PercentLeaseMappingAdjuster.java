package com.acme.finance.leasing.lease.manifest;

public record PercentLeaseMappingAdjuster(double percent) implements LeaseMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
