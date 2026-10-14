package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionCheckpointAdjuster(double step) implements SubmissionCheckpointFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
