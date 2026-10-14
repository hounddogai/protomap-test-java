package com.acme.finance.fpna.variance.variancebundle;

public record CapWeightedVarianceBundleAdjuster(double cap) implements WeightedVarianceBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedVarianceBundle item, double value) {
        return Math.min(value, cap);
    }
}
