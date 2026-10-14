package com.acme.finance.cashmgmt.sweep.segment;

public record SweepSummaryValueDateOffsetAdjuster(double weight) implements SweepSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(SweepSummary item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
