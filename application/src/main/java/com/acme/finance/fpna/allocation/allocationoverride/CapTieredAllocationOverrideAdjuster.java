package com.acme.finance.fpna.allocation.allocationoverride;

public record CapTieredAllocationOverrideAdjuster(double cap) implements TieredAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredAllocationOverride item, double value) {
        return Math.min(value, cap);
    }
}
