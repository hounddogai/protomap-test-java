package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachSegmentAdjuster(double step) implements PolicyBreachSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
