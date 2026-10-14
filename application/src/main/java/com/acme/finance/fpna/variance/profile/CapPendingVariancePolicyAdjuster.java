package com.acme.finance.fpna.variance.profile;

public record CapPendingVariancePolicyAdjuster(double cap) implements PendingVariancePolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingVariancePolicy item, double value) {
        return Math.min(value, cap);
    }
}
