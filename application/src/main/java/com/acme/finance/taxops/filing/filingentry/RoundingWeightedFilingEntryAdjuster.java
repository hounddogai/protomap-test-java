package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedFilingEntryAdjuster(double step) implements WeightedFilingEntryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedFilingEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
