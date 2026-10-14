package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingPolicyBreachSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingPolicyBreachSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingPolicyBreachSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
