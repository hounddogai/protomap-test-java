package com.acme.finance.regreport.submission.submissionmetric;

public record SubmissionBaselineRetriesOffsetAdjuster(double weight) implements SubmissionBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(SubmissionBaseline item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
