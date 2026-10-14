package com.acme.finance.taxops.provision.threshold;

public record CapProvisionThresholdAdjuster(double cap) implements ProvisionThresholdModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionThreshold item, double value) {
        return Math.min(value, cap);
    }
}
