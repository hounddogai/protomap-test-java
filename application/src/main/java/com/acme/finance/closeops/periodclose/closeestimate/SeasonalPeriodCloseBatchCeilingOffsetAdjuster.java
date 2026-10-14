package com.acme.finance.closeops.periodclose.closeestimate;

public record SeasonalPeriodCloseBatchCeilingOffsetAdjuster(double weight) implements SeasonalPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(SeasonalPeriodCloseBatch item, double value) {
        return value + item.getCeiling() * weight;
    }
}
