package com.acme.finance.fpna.allocation.request;

public record PercentAllocationRequestAdjuster(double percent) implements AllocationRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
