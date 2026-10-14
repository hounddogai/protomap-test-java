package com.acme.finance.taxops.filing.filingmanifest;

public record CapWeightedFilingEstimateAdjuster(double cap) implements WeightedFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedFilingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
