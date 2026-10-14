package com.acme.finance.regreport.submission.summary;

public record SubmissionSummaryExposureOffsetAdjuster(double weight) implements SubmissionSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(SubmissionSummary item, double value) {
        return value + item.getExposure() * weight;
    }
}
