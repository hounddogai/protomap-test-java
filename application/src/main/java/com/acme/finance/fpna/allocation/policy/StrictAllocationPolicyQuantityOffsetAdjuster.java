package com.acme.finance.fpna.allocation.policy;

public record StrictAllocationPolicyQuantityOffsetAdjuster(double weight) implements StrictAllocationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(StrictAllocationPolicy item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
