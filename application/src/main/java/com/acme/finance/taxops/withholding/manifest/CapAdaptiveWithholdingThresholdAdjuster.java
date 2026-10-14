package com.acme.finance.taxops.withholding.manifest;

public record CapAdaptiveWithholdingThresholdAdjuster(double cap) implements AdaptiveWithholdingThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveWithholdingThreshold item, double value) {
        return Math.min(value, cap);
    }
}
