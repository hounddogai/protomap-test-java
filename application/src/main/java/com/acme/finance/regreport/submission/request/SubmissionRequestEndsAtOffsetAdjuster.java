package com.acme.finance.regreport.submission.request;

public record SubmissionRequestEndsAtOffsetAdjuster(double weight) implements SubmissionRequestFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(SubmissionRequest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
