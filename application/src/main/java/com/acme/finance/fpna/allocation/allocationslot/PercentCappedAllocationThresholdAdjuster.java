package com.acme.finance.fpna.allocation.allocationslot;

public record PercentCappedAllocationThresholdAdjuster(double percent) implements CappedAllocationThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedAllocationThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
