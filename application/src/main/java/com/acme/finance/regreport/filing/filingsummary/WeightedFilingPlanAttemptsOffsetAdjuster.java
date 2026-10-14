package com.acme.finance.regreport.filing.filingsummary;

public record WeightedFilingPlanAttemptsOffsetAdjuster(double weight) implements WeightedFilingPlanStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(WeightedFilingPlan item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
