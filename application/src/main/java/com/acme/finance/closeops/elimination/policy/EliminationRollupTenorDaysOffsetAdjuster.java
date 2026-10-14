package com.acme.finance.closeops.elimination.policy;

public record EliminationRollupTenorDaysOffsetAdjuster(double weight) implements EliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(EliminationRollup item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
