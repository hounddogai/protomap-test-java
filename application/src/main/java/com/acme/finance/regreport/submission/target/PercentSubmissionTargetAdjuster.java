package com.acme.finance.regreport.submission.target;

public record PercentSubmissionTargetAdjuster(double percent) implements SubmissionTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
