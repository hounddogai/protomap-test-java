package com.acme.finance.leasing.lease.exception;

public record CapLeaseExceptionAdjuster(double cap) implements LeaseExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseException item, double value) {
        return Math.min(value, cap);
    }
}
