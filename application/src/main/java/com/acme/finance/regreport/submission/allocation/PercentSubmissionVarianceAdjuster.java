package com.acme.finance.regreport.submission.allocation;

public record PercentSubmissionVarianceAdjuster(double percent) implements SubmissionVarianceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
