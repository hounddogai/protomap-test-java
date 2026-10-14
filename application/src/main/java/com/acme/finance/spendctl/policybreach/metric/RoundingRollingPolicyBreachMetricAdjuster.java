package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingPolicyBreachMetricAdjuster(double step) implements RollingPolicyBreachMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingPolicyBreachMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
