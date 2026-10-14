package com.acme.finance.fpna.allocation.estimate;

public record MinimumAllocationEstimateAdjuster(double minimum) implements AllocationEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
