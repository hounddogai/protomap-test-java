package com.acme.finance.fpna.variance.metric;

public record CapVarianceAllocationAdjuster(double cap) implements VarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceAllocation item, double value) {
        return Math.min(value, cap);
    }
}
