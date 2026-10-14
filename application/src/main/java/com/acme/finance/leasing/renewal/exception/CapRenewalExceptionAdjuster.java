package com.acme.finance.leasing.renewal.exception;

public record CapRenewalExceptionAdjuster(double cap) implements RenewalExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalException item, double value) {
        return Math.min(value, cap);
    }
}
