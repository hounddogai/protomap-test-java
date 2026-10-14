package com.acme.finance.fpna.allocation.allocationslot;

public record FallbackAllocationOverrideQuantityOffsetAdjuster(
        double weight) implements FallbackAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(FallbackAllocationOverride item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
