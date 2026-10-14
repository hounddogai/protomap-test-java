package com.acme.finance.cashmgmt.cashposition.target;

public record LenientCashPositionTargetBatchSizeOffsetAdjuster(
        double weight) implements LenientCashPositionTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(LenientCashPositionTarget item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
