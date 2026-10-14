package com.acme.finance.fpna.allocation.bundle;

public record CapSeasonalAllocationBundleAdjuster(double cap) implements SeasonalAllocationBundleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalAllocationBundle item, double value) {
        return Math.min(value, cap);
    }
}
