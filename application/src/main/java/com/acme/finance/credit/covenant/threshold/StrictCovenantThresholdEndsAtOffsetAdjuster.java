package com.acme.finance.credit.covenant.threshold;

public record StrictCovenantThresholdEndsAtOffsetAdjuster(double weight) implements StrictCovenantThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(StrictCovenantThreshold item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
