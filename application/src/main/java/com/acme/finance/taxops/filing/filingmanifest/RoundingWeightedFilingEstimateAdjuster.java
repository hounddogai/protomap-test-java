package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedFilingEstimateAdjuster(double step) implements WeightedFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedFilingEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
