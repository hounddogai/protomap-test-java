package com.acme.finance.taxops.filing.entry;

public record CapDefaultFilingVarianceAdjuster(double cap) implements DefaultFilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultFilingVariance item, double value) {
        return Math.min(value, cap);
    }
}
