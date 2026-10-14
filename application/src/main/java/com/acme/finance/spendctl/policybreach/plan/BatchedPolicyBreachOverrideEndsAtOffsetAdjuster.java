package com.acme.finance.spendctl.policybreach.plan;

public record BatchedPolicyBreachOverrideEndsAtOffsetAdjuster(
        double weight) implements BatchedPolicyBreachOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(BatchedPolicyBreachOverride item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
