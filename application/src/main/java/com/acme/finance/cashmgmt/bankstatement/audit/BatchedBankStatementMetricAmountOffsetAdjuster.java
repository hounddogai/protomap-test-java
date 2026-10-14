package com.acme.finance.cashmgmt.bankstatement.audit;

public record BatchedBankStatementMetricAmountOffsetAdjuster(
        double weight) implements BatchedBankStatementMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(BatchedBankStatementMetric item, double value) {
        return value + item.getAmount() * weight;
    }
}
