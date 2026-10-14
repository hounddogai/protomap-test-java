package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingPolicyBreachMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingPolicyBreachMetricFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingPolicyBreachMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
