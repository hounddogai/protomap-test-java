package com.acme.finance.regreport.submission.request;

public record PercentSubmissionRequestAdjuster(double percent) implements SubmissionRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
