package com.acme.finance.regreport.submission.reservation;

public record CapSubmissionGroupAdjuster(double cap) implements SubmissionGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionGroup item, double value) {
        return Math.min(value, cap);
    }
}
