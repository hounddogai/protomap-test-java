package com.acme.finance.regreport.submission.draft;

public record ManualSubmissionRecordBatchSizeOffsetAdjuster(double weight) implements ManualSubmissionRecordFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ManualSubmissionRecord item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
