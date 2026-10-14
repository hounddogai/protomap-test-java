package com.acme.finance.regreport.submission.exception;

public record PercentScheduledSubmissionProfileAdjuster(double percent) implements ScheduledSubmissionProfileFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledSubmissionProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
