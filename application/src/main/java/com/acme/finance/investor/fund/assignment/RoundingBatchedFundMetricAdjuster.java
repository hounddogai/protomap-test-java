package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedFundMetricAdjuster(double step) implements BatchedFundMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedFundMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
