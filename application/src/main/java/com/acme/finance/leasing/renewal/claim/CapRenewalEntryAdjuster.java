package com.acme.finance.leasing.renewal.claim;

public record CapRenewalEntryAdjuster(double cap) implements RenewalEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalEntry item, double value) {
        return Math.min(value, cap);
    }
}
