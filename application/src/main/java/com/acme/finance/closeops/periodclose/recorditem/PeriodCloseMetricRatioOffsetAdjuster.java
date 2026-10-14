package com.acme.finance.closeops.periodclose.recorditem;

public record PeriodCloseMetricRatioOffsetAdjuster(double weight) implements PeriodCloseMetricStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseMetric item, double value) {
        return value + item.getRatio() * weight;
    }
}
