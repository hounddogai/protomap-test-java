package com.acme.finance.cashmgmt.cashposition.segment;

public record CashPositionBaselineCreatedAtOffsetAdjuster(double weight) implements CashPositionBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(CashPositionBaseline item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
