package com.acme.finance.investor.allocation.allocationvariance;

public record MinimumPrimaryAllocationVarianceAdjuster(double minimum) implements PrimaryAllocationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryAllocationVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
