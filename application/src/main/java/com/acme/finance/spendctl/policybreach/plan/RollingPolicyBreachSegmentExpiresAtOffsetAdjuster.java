package com.acme.finance.spendctl.policybreach.plan;

public record RollingPolicyBreachSegmentExpiresAtOffsetAdjuster(
        double weight) implements RollingPolicyBreachSegmentFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(RollingPolicyBreachSegment item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
