package com.acme.finance.fpna.allocation.allocationslot;

public record CappedAllocationThresholdAttemptsOffsetAdjuster(double weight) implements CappedAllocationThresholdStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(CappedAllocationThreshold item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
