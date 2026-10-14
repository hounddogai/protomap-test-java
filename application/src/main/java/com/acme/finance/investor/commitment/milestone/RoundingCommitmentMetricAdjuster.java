package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentMetricAdjuster(double step) implements CommitmentMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
