package com.acme.finance.fpna.variance.threshold;

public record CapPrimaryVarianceThresholdAdjuster(double cap) implements PrimaryVarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryVarianceThreshold item, double value) {
        return Math.min(value, cap);
    }
}
