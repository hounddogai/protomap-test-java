package com.acme.finance.spendctl.spendlimit.budget;

public record GlobalSpendLimitMetricRevisionOffsetAdjuster(double weight) implements GlobalSpendLimitMetricFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(GlobalSpendLimitMetric item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
