package com.acme.finance.fpna.variance.cycle;

public record CapVarianceRollupAdjuster(double cap) implements VarianceRollupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceRollup item, double value) {
        return Math.min(value, cap);
    }
}
