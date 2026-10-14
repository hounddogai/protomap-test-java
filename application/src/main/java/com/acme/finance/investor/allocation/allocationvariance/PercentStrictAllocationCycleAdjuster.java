package com.acme.finance.investor.allocation.allocationvariance;

public record PercentStrictAllocationCycleAdjuster(double percent) implements StrictAllocationCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictAllocationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
