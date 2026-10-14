package com.acme.finance.leasing.renewal.summary;

public record RenewalAllocationExpiresAtOffsetAdjuster(double weight) implements RenewalAllocationStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(RenewalAllocation item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
