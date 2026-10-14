package com.acme.finance.leasing.renewal.tier;

public record CapRenewalBatchAdjuster(double cap) implements RenewalBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalBatch item, double value) {
        return Math.min(value, cap);
    }
}
