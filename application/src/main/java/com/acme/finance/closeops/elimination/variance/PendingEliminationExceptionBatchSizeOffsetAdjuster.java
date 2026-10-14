package com.acme.finance.closeops.elimination.variance;

public record PendingEliminationExceptionBatchSizeOffsetAdjuster(
        double weight) implements PendingEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PendingEliminationException item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
