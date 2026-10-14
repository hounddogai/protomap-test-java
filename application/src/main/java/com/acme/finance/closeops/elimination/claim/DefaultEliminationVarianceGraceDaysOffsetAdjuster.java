package com.acme.finance.closeops.elimination.claim;

public record DefaultEliminationVarianceGraceDaysOffsetAdjuster(
        double weight) implements DefaultEliminationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(DefaultEliminationVariance item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
