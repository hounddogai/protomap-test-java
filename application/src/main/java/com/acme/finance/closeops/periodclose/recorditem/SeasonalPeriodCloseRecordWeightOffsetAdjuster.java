package com.acme.finance.closeops.periodclose.recorditem;

public record SeasonalPeriodCloseRecordWeightOffsetAdjuster(
        double weight) implements SeasonalPeriodCloseRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(SeasonalPeriodCloseRecord item, double value) {
        return value + item.getWeight() * weight;
    }
}
