package com.acme.finance.fpna.variance.template;

public record CapVarianceOverrideAdjuster(double cap) implements VarianceOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceOverride item, double value) {
        return Math.min(value, cap);
    }
}
