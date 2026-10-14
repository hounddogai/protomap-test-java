package com.acme.finance.spendctl.policybreach.plan;

public record CapRollingPolicyBreachSegmentAdjuster(double cap) implements RollingPolicyBreachSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPolicyBreachSegment item, double value) {
        return Math.min(value, cap);
    }
}
