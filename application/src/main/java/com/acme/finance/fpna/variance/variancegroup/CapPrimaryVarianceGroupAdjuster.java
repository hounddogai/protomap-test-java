package com.acme.finance.fpna.variance.variancegroup;

public record CapPrimaryVarianceGroupAdjuster(double cap) implements PrimaryVarianceGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryVarianceGroup item, double value) {
        return Math.min(value, cap);
    }
}
