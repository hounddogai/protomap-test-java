package com.acme.finance.taxops.filing.filingmanifest;

public record PercentWeightedFilingEstimateAdjuster(double percent) implements WeightedFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedFilingEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
