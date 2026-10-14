package com.acme.finance.investor.nav.checkpoint;

public record CapNavThresholdAdjuster(double cap) implements NavThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavThreshold item, double value) {
        return Math.min(value, cap);
    }
}
