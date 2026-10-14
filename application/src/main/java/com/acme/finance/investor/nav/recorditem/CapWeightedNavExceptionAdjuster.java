package com.acme.finance.investor.nav.recorditem;

public record CapWeightedNavExceptionAdjuster(double cap) implements WeightedNavExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedNavException item, double value) {
        return Math.min(value, cap);
    }
}
