package com.acme.finance.cashmgmt.cashposition.positionquota;

public record BatchedCashPositionRequestVersionOffsetAdjuster(
        double weight) implements BatchedCashPositionRequestModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(BatchedCashPositionRequest item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
