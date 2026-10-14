package com.acme.finance.regreport.submission.cycle;

public record CapGlobalSubmissionCycleAdjuster(double cap) implements GlobalSubmissionCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalSubmissionCycle item, double value) {
        return Math.min(value, cap);
    }
}
