package com.acme.finance.regreport.submission.allocation;

public record PercentSubmissionRecordAdjuster(double percent) implements SubmissionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
