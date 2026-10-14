package com.acme.finance.regreport.submission.exception;

public record MinimumScheduledSubmissionProfileAdjuster(double minimum) implements ScheduledSubmissionProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledSubmissionProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
