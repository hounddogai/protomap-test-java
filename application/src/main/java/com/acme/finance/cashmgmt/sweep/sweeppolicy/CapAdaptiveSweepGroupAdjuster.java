package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public record CapAdaptiveSweepGroupAdjuster(double cap) implements AdaptiveSweepGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveSweepGroup item, double value) {
        return Math.min(value, cap);
    }
}
