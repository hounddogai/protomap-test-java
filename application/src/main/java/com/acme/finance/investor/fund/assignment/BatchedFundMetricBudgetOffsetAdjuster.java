package com.acme.finance.investor.fund.assignment;

public record BatchedFundMetricBudgetOffsetAdjuster(double weight) implements BatchedFundMetricFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(BatchedFundMetric item, double value) {
        return value + item.getBudget() * weight;
    }
}
