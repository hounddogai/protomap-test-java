package com.acme.finance.regreport.submission.submissionadjustment;

public record SubmissionCheckpointQuantityOffsetAdjuster(double weight) implements SubmissionCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(SubmissionCheckpoint item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
