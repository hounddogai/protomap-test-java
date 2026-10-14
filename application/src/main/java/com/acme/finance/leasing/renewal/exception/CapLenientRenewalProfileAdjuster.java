package com.acme.finance.leasing.renewal.exception;

public record CapLenientRenewalProfileAdjuster(double cap) implements LenientRenewalProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRenewalProfile item, double value) {
        return Math.min(value, cap);
    }
}
