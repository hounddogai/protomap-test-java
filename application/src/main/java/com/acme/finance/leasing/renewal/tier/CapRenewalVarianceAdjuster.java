package com.acme.finance.leasing.renewal.tier;

public record CapRenewalVarianceAdjuster(double cap) implements RenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalVariance item, double value) {
        return Math.min(value, cap);
    }
}
