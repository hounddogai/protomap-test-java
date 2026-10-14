package com.acme.finance.cashmgmt.pool.threshold;

public record CapWeightedPoolTemplateAdjuster(double cap) implements WeightedPoolTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPoolTemplate item, double value) {
        return Math.min(value, cap);
    }
}
