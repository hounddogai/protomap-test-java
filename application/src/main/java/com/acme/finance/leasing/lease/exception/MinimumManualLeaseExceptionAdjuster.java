package com.acme.finance.leasing.lease.exception;

public record MinimumManualLeaseExceptionAdjuster(double minimum) implements ManualLeaseExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualLeaseException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
