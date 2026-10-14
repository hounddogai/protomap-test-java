package com.acme.finance.closeops.consolidation.digest;

public record ConsolidationDigestEndsAtOffsetAdjuster(double weight) implements ConsolidationDigestFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(ConsolidationDigest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
