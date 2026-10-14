package com.acme.finance.regreport.submission.exception;

public record CapStrictSubmissionExceptionAdjuster(double cap) implements StrictSubmissionExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictSubmissionException item, double value) {
        return Math.min(value, cap);
    }
}
