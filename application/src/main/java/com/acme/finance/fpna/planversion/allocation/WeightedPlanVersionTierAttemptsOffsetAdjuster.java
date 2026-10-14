package com.acme.finance.fpna.planversion.allocation;

public record WeightedPlanVersionTierAttemptsOffsetAdjuster(double weight) implements WeightedPlanVersionTierModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(WeightedPlanVersionTier item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
