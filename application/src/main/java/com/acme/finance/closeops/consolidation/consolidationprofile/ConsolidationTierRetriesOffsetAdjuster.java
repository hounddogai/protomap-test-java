package com.acme.finance.closeops.consolidation.consolidationprofile;

public record ConsolidationTierRetriesOffsetAdjuster(double weight) implements ConsolidationTierFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ConsolidationTier item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
