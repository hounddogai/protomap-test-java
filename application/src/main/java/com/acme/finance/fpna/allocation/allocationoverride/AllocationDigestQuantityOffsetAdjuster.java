package com.acme.finance.fpna.allocation.allocationoverride;

public record AllocationDigestQuantityOffsetAdjuster(double weight) implements AllocationDigestModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(AllocationDigest item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
