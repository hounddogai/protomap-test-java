package com.acme.finance.leasing.remeasurement.allocation;

public record PercentRemeasurementAllocationAdjuster(double percent) implements RemeasurementAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
