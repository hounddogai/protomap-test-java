package com.acme.finance.regreport.submission.exception;

public record CapAdaptiveSubmissionWindowAdjuster(double cap) implements AdaptiveSubmissionWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveSubmissionWindow item, double value) {
        return Math.min(value, cap);
    }
}
