package com.acme.finance.regreport.submission.profile;

public record PercentSubmissionProfileAdjuster(double percent) implements SubmissionProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
