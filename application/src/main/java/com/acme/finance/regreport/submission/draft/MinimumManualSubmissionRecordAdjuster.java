package com.acme.finance.regreport.submission.draft;

public record MinimumManualSubmissionRecordAdjuster(double minimum) implements ManualSubmissionRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualSubmissionRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
