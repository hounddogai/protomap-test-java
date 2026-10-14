package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedPolicyBreachMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedPolicyBreachMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedPolicyBreachMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
