package com.acme.finance.regreport.submission.allocation;

public record MinimumSubmissionRecordAdjuster(double minimum) implements SubmissionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
