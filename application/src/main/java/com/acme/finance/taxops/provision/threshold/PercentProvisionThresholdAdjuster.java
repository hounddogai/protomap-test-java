package com.acme.finance.taxops.provision.threshold;

public record PercentProvisionThresholdAdjuster(double percent) implements ProvisionThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
