package com.acme.finance.closeops.consolidation.review;

public record FallbackConsolidationRollupUpdatedAtOffsetAdjuster(
        double weight) implements FallbackConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(FallbackConsolidationRollup item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
