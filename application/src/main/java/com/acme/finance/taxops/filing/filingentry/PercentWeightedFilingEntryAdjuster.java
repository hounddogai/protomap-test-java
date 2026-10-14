package com.acme.finance.taxops.filing.filingentry;

public record PercentWeightedFilingEntryAdjuster(double percent) implements WeightedFilingEntryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedFilingEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
