package com.acme.finance.regreport.submission.window;

public record SubmissionBatchScoreOffsetAdjuster(double weight) implements SubmissionBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(SubmissionBatch item, double value) {
        return value + item.getScore() * weight;
    }
}
