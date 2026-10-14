package com.acme.finance.taxops.filing.filingentry;

public record MinimumWeightedFilingEntryAdjuster(double minimum) implements WeightedFilingEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedFilingEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
