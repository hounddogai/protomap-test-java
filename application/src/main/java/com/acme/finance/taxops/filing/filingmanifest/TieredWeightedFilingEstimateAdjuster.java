package com.acme.finance.taxops.filing.filingmanifest;

import java.util.List;

public record TieredWeightedFilingEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedFilingEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
