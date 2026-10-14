package com.acme.finance.investor.nav.batch;

public record NavBatchExpiresAtOffsetAdjuster(double weight) implements NavBatchFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(NavBatch item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
