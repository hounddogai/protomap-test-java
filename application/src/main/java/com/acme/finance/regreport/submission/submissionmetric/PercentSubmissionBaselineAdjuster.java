package com.acme.finance.regreport.submission.submissionmetric;

public record PercentSubmissionBaselineAdjuster(double percent) implements SubmissionBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
