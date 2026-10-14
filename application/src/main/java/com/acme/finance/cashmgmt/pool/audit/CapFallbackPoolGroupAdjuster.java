package com.acme.finance.cashmgmt.pool.audit;

public record CapFallbackPoolGroupAdjuster(double cap) implements FallbackPoolGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPoolGroup item, double value) {
        return Math.min(value, cap);
    }
}
