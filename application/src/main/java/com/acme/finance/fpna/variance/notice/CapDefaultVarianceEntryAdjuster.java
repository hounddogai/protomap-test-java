package com.acme.finance.fpna.variance.notice;

public record CapDefaultVarianceEntryAdjuster(double cap) implements DefaultVarianceEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultVarianceEntry item, double value) {
        return Math.min(value, cap);
    }
}
