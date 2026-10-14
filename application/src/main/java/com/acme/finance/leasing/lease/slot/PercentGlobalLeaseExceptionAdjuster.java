package com.acme.finance.leasing.lease.slot;

public record PercentGlobalLeaseExceptionAdjuster(double percent) implements GlobalLeaseExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalLeaseException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
