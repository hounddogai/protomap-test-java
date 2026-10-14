package com.acme.finance.regreport.submission.tier;

public record PercentSubmissionRollupAdjuster(double percent) implements SubmissionRollupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
