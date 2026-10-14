package com.acme.finance.taxops.filing.manifest;

public record FilingTargetBudgetOffsetAdjuster(double weight) implements FilingTargetStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(FilingTarget item, double value) {
        return value + item.getBudget() * weight;
    }
}
