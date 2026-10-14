package com.acme.finance.leasing.lease.threshold;

public record LeaseThresholdBudgetOffsetAdjuster(double weight) implements LeaseThresholdStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(LeaseThreshold item, double value) {
        return value + item.getBudget() * weight;
    }
}
