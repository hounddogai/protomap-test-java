package com.acme.finance.investor.nav.threshold;

public record CapNavSegmentAdjuster(double cap) implements NavSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavSegment item, double value) {
        return Math.min(value, cap);
    }
}
