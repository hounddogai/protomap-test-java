package com.acme.finance.investor.allocation.allocationwindow;

public record MinimumWeightedAllocationEstimateAdjuster(double minimum) implements WeightedAllocationEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedAllocationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
