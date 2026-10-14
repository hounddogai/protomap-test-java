package com.acme.finance.investor.distribution.distributionmanifest;

public record CapDistributionEntryAdjuster(double cap) implements DistributionEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionEntry item, double value) {
        return Math.min(value, cap);
    }
}
