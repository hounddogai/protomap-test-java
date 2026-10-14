package com.acme.finance.fpna.allocation.allocationslot;

public record CapCappedAllocationThresholdAdjuster(double cap) implements CappedAllocationThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedAllocationThreshold item, double value) {
        return Math.min(value, cap);
    }
}
