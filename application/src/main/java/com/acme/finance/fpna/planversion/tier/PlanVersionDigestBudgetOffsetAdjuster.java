package com.acme.finance.fpna.planversion.tier;

public record PlanVersionDigestBudgetOffsetAdjuster(double weight) implements PlanVersionDigestFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(PlanVersionDigest item, double value) {
        return value + item.getBudget() * weight;
    }
}
