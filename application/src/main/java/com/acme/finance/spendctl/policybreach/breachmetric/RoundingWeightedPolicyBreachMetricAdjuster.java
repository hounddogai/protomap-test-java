package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPolicyBreachMetricAdjuster(double step) implements WeightedPolicyBreachMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPolicyBreachMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
