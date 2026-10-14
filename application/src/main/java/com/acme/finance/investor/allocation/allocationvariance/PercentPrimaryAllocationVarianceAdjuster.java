package com.acme.finance.investor.allocation.allocationvariance;

public record PercentPrimaryAllocationVarianceAdjuster(double percent) implements PrimaryAllocationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryAllocationVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
