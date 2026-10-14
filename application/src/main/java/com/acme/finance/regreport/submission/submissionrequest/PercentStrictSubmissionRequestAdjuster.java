package com.acme.finance.regreport.submission.submissionrequest;

public record PercentStrictSubmissionRequestAdjuster(double percent) implements StrictSubmissionRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictSubmissionRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
