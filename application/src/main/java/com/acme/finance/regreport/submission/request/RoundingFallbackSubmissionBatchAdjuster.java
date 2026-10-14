package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackSubmissionBatchAdjuster(double step) implements FallbackSubmissionBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackSubmissionBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
