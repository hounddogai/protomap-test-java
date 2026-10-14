package com.acme.finance.regreport.submission.metric;

public record PercentSubmissionMetricAdjuster(double percent) implements SubmissionMetricModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
