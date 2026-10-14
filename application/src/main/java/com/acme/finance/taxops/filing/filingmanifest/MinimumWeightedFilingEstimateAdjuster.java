package com.acme.finance.taxops.filing.filingmanifest;

public record MinimumWeightedFilingEstimateAdjuster(double minimum) implements WeightedFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedFilingEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
