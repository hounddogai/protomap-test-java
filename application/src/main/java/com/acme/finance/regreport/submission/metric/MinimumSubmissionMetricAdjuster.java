package com.acme.finance.regreport.submission.metric;

public record MinimumSubmissionMetricAdjuster(double minimum) implements SubmissionMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
