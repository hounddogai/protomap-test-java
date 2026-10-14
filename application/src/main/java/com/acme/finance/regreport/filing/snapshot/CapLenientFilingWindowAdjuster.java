package com.acme.finance.regreport.filing.snapshot;

public record CapLenientFilingWindowAdjuster(double cap) implements LenientFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientFilingWindow item, double value) {
        return Math.min(value, cap);
    }
}
