package com.acme.finance.fpna.allocation.allocationslot;

public record PercentFallbackAllocationOverrideAdjuster(double percent) implements FallbackAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackAllocationOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
