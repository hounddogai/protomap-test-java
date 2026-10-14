package com.acme.finance.taxops.provision.provisionthreshold;

public record CapStrictProvisionThresholdAdjuster(double cap) implements StrictProvisionThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictProvisionThreshold item, double value) {
        return Math.min(value, cap);
    }
}
