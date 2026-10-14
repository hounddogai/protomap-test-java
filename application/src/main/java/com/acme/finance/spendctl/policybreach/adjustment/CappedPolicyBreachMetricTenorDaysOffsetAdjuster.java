package com.acme.finance.spendctl.policybreach.adjustment;

public record CappedPolicyBreachMetricTenorDaysOffsetAdjuster(
        double weight) implements CappedPolicyBreachMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(CappedPolicyBreachMetric item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
