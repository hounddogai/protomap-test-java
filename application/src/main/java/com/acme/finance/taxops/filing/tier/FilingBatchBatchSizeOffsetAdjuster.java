package com.acme.finance.taxops.filing.tier;

public record FilingBatchBatchSizeOffsetAdjuster(double weight) implements FilingBatchFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(FilingBatch item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
