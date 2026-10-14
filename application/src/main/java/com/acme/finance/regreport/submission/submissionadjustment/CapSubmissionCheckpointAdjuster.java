package com.acme.finance.regreport.submission.submissionadjustment;

public record CapSubmissionCheckpointAdjuster(double cap) implements SubmissionCheckpointFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
