package com.acme.finance.cashmgmt.cashposition.segment;

public record ScheduledCashPositionBundleQuantityOffsetAdjuster(
        double weight) implements ScheduledCashPositionBundleStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(ScheduledCashPositionBundle item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
