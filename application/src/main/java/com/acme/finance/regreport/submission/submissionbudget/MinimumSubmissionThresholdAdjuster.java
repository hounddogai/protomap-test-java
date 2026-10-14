package com.acme.finance.regreport.submission.submissionbudget;

public record MinimumSubmissionThresholdAdjuster(double minimum) implements SubmissionThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
