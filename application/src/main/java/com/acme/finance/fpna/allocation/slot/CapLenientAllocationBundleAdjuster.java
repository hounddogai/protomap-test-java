package com.acme.finance.fpna.allocation.slot;

public record CapLenientAllocationBundleAdjuster(double cap) implements LenientAllocationBundleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientAllocationBundle item, double value) {
        return Math.min(value, cap);
    }
}
