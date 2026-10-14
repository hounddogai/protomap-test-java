package com.acme.finance.spendctl.policybreach.breachmetric;

public record MinimumWeightedPolicyBreachMetricAdjuster(double minimum) implements WeightedPolicyBreachMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPolicyBreachMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
