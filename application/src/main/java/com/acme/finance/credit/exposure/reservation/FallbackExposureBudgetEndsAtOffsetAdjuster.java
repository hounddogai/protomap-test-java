package com.acme.finance.credit.exposure.reservation;

public record FallbackExposureBudgetEndsAtOffsetAdjuster(double weight) implements FallbackExposureBudgetStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(FallbackExposureBudget item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
