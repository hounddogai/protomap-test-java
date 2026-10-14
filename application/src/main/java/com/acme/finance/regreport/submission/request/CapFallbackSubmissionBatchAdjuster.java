package com.acme.finance.regreport.submission.request;

public record CapFallbackSubmissionBatchAdjuster(double cap) implements FallbackSubmissionBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackSubmissionBatch item, double value) {
        return Math.min(value, cap);
    }
}
