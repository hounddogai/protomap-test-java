package com.acme.finance.regreport.submission.exception;

public record CapScheduledSubmissionProfileAdjuster(double cap) implements ScheduledSubmissionProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledSubmissionProfile item, double value) {
        return Math.min(value, cap);
    }
}
