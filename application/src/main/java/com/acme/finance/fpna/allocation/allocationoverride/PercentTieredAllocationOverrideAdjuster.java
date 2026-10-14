package com.acme.finance.fpna.allocation.allocationoverride;

public record PercentTieredAllocationOverrideAdjuster(double percent) implements TieredAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredAllocationOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
