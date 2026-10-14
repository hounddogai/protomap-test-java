package com.acme.finance.fpna.allocation.manifest;

public record PercentPrimaryAllocationExceptionAdjuster(double percent) implements PrimaryAllocationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryAllocationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
