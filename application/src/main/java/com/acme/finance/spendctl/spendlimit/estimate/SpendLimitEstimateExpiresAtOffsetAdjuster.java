package com.acme.finance.spendctl.spendlimit.estimate;

public record SpendLimitEstimateExpiresAtOffsetAdjuster(double weight) implements SpendLimitEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(SpendLimitEstimate item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
