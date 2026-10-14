package com.acme.finance.taxops.filing.filingentry;

import java.util.List;

public record TieredWeightedFilingEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedFilingEntryModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedFilingEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
