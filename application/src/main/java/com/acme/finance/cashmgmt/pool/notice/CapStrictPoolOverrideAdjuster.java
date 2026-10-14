package com.acme.finance.cashmgmt.pool.notice;

public record CapStrictPoolOverrideAdjuster(double cap) implements StrictPoolOverrideModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPoolOverride item, double value) {
        return Math.min(value, cap);
    }
}
