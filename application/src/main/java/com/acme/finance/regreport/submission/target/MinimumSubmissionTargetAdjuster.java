package com.acme.finance.regreport.submission.target;

public record MinimumSubmissionTargetAdjuster(double minimum) implements SubmissionTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
