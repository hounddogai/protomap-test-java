package com.acme.finance.closeops.reconciliation.threshold;

public record FallbackReconciliationRequestBatchSizeOffsetAdjuster(
        double weight) implements FallbackReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(FallbackReconciliationRequest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
