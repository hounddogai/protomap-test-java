package com.acme.finance.regreport.submission.adjustment;

public record MinimumSubmissionOverrideAdjuster(double minimum) implements SubmissionOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
