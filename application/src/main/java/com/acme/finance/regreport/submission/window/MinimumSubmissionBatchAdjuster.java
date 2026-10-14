package com.acme.finance.regreport.submission.window;

public record MinimumSubmissionBatchAdjuster(double minimum) implements SubmissionBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
