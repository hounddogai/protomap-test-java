package com.acme.finance.taxops.provision.provisionthreshold;

public record StrictProvisionThresholdBudgetOffsetAdjuster(double weight) implements StrictProvisionThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(StrictProvisionThreshold item, double value) {
        return value + item.getBudget() * weight;
    }
}
