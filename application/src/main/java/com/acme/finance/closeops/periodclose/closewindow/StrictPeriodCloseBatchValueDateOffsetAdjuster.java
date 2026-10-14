package com.acme.finance.closeops.periodclose.closewindow;

public record StrictPeriodCloseBatchValueDateOffsetAdjuster(double weight) implements StrictPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(StrictPeriodCloseBatch item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
