package com.acme.finance.spendctl.policybreach.breachmetric;

public record WeightedPolicyBreachMetricRateOffsetAdjuster(
        double weight) implements WeightedPolicyBreachMetricModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(WeightedPolicyBreachMetric item, double value) {
        return value + item.getRate() * weight;
    }
}
