package com.acme.finance.investor.allocation.allocationwindow;

public record PercentWeightedAllocationEstimateAdjuster(double percent) implements WeightedAllocationEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedAllocationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
