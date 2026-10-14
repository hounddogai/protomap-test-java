package com.acme.finance.regreport.submission.submissionadjustment;

public record PercentSubmissionCheckpointAdjuster(double percent) implements SubmissionCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
