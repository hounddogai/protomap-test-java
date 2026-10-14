package com.acme.finance.regreport.submission.exception;

public record PercentStrictSubmissionExceptionAdjuster(double percent) implements StrictSubmissionExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictSubmissionException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
