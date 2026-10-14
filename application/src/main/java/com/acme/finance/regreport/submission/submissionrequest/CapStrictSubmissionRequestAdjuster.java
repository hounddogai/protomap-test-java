package com.acme.finance.regreport.submission.submissionrequest;

public record CapStrictSubmissionRequestAdjuster(double cap) implements StrictSubmissionRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictSubmissionRequest item, double value) {
        return Math.min(value, cap);
    }
}
