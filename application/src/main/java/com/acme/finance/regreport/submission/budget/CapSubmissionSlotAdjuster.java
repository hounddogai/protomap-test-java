package com.acme.finance.regreport.submission.budget;

public record CapSubmissionSlotAdjuster(double cap) implements SubmissionSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionSlot item, double value) {
        return Math.min(value, cap);
    }
}
