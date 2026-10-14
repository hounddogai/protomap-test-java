package com.acme.finance.investor.fund.assignment;

public record PercentBatchedFundMetricAdjuster(double percent) implements BatchedFundMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedFundMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
