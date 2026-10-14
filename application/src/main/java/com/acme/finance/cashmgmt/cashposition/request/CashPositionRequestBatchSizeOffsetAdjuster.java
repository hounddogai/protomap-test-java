package com.acme.finance.cashmgmt.cashposition.request;

public record CashPositionRequestBatchSizeOffsetAdjuster(double weight) implements CashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(CashPositionRequest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
