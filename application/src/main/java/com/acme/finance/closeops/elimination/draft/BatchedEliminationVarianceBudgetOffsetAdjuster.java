package com.acme.finance.closeops.elimination.draft;

public record BatchedEliminationVarianceBudgetOffsetAdjuster(double weight) implements BatchedEliminationVarianceStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(BatchedEliminationVariance item, double value) {
        return value + item.getBudget() * weight;
    }
}
