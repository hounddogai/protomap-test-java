package com.acme.finance.taxops.filing.segment;

public record CapFilingProfileAdjuster(double cap) implements FilingProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingProfile item, double value) {
        return Math.min(value, cap);
    }
}
