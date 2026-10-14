package com.acme.finance.fpna.variance.profile;

public record CapVarianceSnapshotAdjuster(double cap) implements VarianceSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
