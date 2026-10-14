package com.acme.finance.fpna.driver.summary;

public record CapAdaptiveDriverWindowAdjuster(double cap) implements AdaptiveDriverWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveDriverWindow item, double value) {
        return Math.min(value, cap);
    }
}
