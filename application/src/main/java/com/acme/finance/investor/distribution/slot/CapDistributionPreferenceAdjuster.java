package com.acme.finance.investor.distribution.slot;

public record CapDistributionPreferenceAdjuster(double cap) implements DistributionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionPreference item, double value) {
        return Math.min(value, cap);
    }
}
