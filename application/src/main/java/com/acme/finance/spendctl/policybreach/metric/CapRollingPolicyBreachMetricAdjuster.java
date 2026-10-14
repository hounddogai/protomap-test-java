package com.acme.finance.spendctl.policybreach.metric;

public record CapRollingPolicyBreachMetricAdjuster(double cap) implements RollingPolicyBreachMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPolicyBreachMetric item, double value) {
        return Math.min(value, cap);
    }
}
