package com.acme.finance.cashmgmt.bankstatement.audit;

public record CapBatchedBankStatementMetricAdjuster(double cap) implements BatchedBankStatementMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedBankStatementMetric item, double value) {
        return Math.min(value, cap);
    }
}
