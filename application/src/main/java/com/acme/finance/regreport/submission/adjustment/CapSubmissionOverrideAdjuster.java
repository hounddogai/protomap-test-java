package com.acme.finance.regreport.submission.adjustment;

public record CapSubmissionOverrideAdjuster(double cap) implements SubmissionOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionOverride item, double value) {
        return Math.min(value, cap);
    }
}
