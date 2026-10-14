package com.acme.finance.fpna.variance.bundle;

public record CapVarianceCycleAdjuster(double cap) implements VarianceCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceCycle item, double value) {
        return Math.min(value, cap);
    }
}
