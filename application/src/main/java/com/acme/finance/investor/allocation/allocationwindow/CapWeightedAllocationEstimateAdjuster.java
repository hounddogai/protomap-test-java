package com.acme.finance.investor.allocation.allocationwindow;

public record CapWeightedAllocationEstimateAdjuster(double cap) implements WeightedAllocationEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedAllocationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
