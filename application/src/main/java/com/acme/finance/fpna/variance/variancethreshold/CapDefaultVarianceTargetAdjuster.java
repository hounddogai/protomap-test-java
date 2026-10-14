package com.acme.finance.fpna.variance.variancethreshold;

public record CapDefaultVarianceTargetAdjuster(double cap) implements DefaultVarianceTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultVarianceTarget item, double value) {
        return Math.min(value, cap);
    }
}
