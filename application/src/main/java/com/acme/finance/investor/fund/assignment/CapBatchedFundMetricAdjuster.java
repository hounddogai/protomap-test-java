package com.acme.finance.investor.fund.assignment;

public record CapBatchedFundMetricAdjuster(double cap) implements BatchedFundMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedFundMetric item, double value) {
        return Math.min(value, cap);
    }
}
