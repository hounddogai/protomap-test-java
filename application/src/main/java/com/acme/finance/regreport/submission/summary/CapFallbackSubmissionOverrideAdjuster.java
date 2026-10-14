package com.acme.finance.regreport.submission.summary;

public record CapFallbackSubmissionOverrideAdjuster(double cap) implements FallbackSubmissionOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackSubmissionOverride item, double value) {
        return Math.min(value, cap);
    }
}
