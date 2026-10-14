package com.acme.finance.leasing.lease.threshold;

public record PercentDefaultLeaseTargetAdjuster(double percent) implements DefaultLeaseTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultLeaseTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
