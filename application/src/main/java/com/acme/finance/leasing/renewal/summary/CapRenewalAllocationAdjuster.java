package com.acme.finance.leasing.renewal.summary;

public record CapRenewalAllocationAdjuster(double cap) implements RenewalAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalAllocation item, double value) {
        return Math.min(value, cap);
    }
}
