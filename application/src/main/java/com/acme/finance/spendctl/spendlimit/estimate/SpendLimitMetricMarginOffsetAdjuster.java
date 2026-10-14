package com.acme.finance.spendctl.spendlimit.estimate;

public record SpendLimitMetricMarginOffsetAdjuster(double weight) implements SpendLimitMetricStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(SpendLimitMetric item, double value) {
        return value + item.getMargin() * weight;
    }
}
