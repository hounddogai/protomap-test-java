package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingPolicyBreachSegmentAdjuster(double step) implements RollingPolicyBreachSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingPolicyBreachSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
