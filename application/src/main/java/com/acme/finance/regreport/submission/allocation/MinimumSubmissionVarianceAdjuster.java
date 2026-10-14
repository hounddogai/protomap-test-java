package com.acme.finance.regreport.submission.allocation;

public record MinimumSubmissionVarianceAdjuster(double minimum) implements SubmissionVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
