package com.acme.finance.regreport.submission.exception;

public record PercentAdaptiveSubmissionWindowAdjuster(double percent) implements AdaptiveSubmissionWindowStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveSubmissionWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
