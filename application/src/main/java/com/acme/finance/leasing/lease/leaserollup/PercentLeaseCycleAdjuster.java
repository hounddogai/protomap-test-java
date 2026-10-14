package com.acme.finance.leasing.lease.leaserollup;

public record PercentLeaseCycleAdjuster(double percent) implements LeaseCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
