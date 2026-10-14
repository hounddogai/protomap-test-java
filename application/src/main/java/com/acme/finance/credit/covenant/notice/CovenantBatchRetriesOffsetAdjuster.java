package com.acme.finance.credit.covenant.notice;

public record CovenantBatchRetriesOffsetAdjuster(double weight) implements CovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(CovenantBatch item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
