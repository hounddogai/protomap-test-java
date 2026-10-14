package com.acme.finance.fpna.allocation.manifest;

public record PrimaryAllocationExceptionCreatedAtOffsetAdjuster(
        double weight) implements PrimaryAllocationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PrimaryAllocationException item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
