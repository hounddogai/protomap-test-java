package com.acme.finance.regreport.submission.target;

public record SubmissionTargetValueDateOffsetAdjuster(double weight) implements SubmissionTargetFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(SubmissionTarget item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
