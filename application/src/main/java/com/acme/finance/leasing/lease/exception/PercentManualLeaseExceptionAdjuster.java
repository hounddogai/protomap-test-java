package com.acme.finance.leasing.lease.exception;

public record PercentManualLeaseExceptionAdjuster(double percent) implements ManualLeaseExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualLeaseException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
