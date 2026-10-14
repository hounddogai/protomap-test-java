package com.acme.finance.cashmgmt.cashposition.request;

public record CashPositionTargetRevisionOffsetAdjuster(double weight) implements CashPositionTargetStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(CashPositionTarget item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
