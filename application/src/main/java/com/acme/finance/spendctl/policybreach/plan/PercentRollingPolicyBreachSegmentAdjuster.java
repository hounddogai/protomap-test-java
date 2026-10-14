package com.acme.finance.spendctl.policybreach.plan;

public record PercentRollingPolicyBreachSegmentAdjuster(double percent) implements RollingPolicyBreachSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingPolicyBreachSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
