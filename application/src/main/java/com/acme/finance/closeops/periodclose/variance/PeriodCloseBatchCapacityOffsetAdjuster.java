package com.acme.finance.closeops.periodclose.variance;

public record PeriodCloseBatchCapacityOffsetAdjuster(double weight) implements PeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseBatch item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
