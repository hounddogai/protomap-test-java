package com.acme.finance.regreport.submission.request;

public record PercentFallbackSubmissionBatchAdjuster(double percent) implements FallbackSubmissionBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackSubmissionBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
