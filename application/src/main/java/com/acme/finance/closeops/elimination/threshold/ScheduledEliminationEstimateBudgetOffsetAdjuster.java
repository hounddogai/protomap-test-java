package com.acme.finance.closeops.elimination.threshold;

public record ScheduledEliminationEstimateBudgetOffsetAdjuster(
        double weight) implements ScheduledEliminationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ScheduledEliminationEstimate item, double value) {
        return value + item.getBudget() * weight;
    }
}
