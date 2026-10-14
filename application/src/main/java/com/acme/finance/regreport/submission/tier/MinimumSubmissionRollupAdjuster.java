package com.acme.finance.regreport.submission.tier;

public record MinimumSubmissionRollupAdjuster(double minimum) implements SubmissionRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
