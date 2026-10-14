package com.acme.finance.regreport.submission.summary;

public record PercentDefaultSubmissionRollupAdjuster(double percent) implements DefaultSubmissionRollupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultSubmissionRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
