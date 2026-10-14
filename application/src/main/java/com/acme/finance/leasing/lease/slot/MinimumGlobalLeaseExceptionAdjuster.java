package com.acme.finance.leasing.lease.slot;

public record MinimumGlobalLeaseExceptionAdjuster(double minimum) implements GlobalLeaseExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalLeaseException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
