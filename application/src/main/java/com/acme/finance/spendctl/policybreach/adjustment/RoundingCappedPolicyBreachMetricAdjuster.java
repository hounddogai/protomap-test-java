package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedPolicyBreachMetricAdjuster(double step) implements CappedPolicyBreachMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedPolicyBreachMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
