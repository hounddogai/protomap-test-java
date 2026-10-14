package com.acme.finance.regreport.submission.request;

public record MinimumFallbackSubmissionBatchAdjuster(double minimum) implements FallbackSubmissionBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackSubmissionBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
