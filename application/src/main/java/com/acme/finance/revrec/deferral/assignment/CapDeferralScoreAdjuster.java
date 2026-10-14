package com.acme.finance.revrec.deferral.assignment;

public record CapDeferralScoreAdjuster(double cap) implements DeferralScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralScore item, double value) {
        return Math.min(value, cap);
    }
}
