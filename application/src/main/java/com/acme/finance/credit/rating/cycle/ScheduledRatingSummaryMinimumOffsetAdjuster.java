package com.acme.finance.credit.rating.cycle;

public record ScheduledRatingSummaryMinimumOffsetAdjuster(double weight) implements ScheduledRatingSummaryStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(ScheduledRatingSummary item, double value) {
        return value + item.getMinimum() * weight;
    }
}
