package com.acme.finance.investor.commitment.threshold;

public record PercentScheduledCommitmentMetricAdjuster(double percent) implements ScheduledCommitmentMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCommitmentMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
