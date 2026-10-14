package com.acme.finance.investor.allocation.metric;

public record AllocationTierRevisionOffsetAdjuster(double weight) implements AllocationTierStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(AllocationTier item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
