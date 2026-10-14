package com.acme.finance.regreport.submission.allocation;

public record CapSubmissionVarianceAdjuster(double cap) implements SubmissionVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionVariance item, double value) {
        return Math.min(value, cap);
    }
}
