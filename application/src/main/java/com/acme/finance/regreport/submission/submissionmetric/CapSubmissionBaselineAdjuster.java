package com.acme.finance.regreport.submission.submissionmetric;

public record CapSubmissionBaselineAdjuster(double cap) implements SubmissionBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionBaseline item, double value) {
        return Math.min(value, cap);
    }
}
