package com.acme.finance.taxops.filing.filingentry;

public record CapWeightedFilingEntryAdjuster(double cap) implements WeightedFilingEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedFilingEntry item, double value) {
        return Math.min(value, cap);
    }
}
