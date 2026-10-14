package com.acme.finance.regreport.submission.submissionrequest;

public record PercentSubmissionPreferenceAdjuster(double percent) implements SubmissionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
