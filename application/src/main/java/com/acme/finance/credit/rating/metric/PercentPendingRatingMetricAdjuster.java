package com.acme.finance.credit.rating.metric;

public record PercentPendingRatingMetricAdjuster(double percent) implements PendingRatingMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingRatingMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
