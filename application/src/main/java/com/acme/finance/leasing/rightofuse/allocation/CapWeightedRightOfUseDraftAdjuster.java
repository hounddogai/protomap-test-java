package com.acme.finance.leasing.rightofuse.allocation;

public record CapWeightedRightOfUseDraftAdjuster(double cap) implements WeightedRightOfUseDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedRightOfUseDraft item, double value) {
        return Math.min(value, cap);
    }
}
