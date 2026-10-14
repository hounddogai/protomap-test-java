package com.acme.finance.spendctl.policybreach.assignment;

public record WeightedPolicyBreachSummaryBatchSizeOffsetAdjuster(
        double weight) implements WeightedPolicyBreachSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(WeightedPolicyBreachSummary item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
