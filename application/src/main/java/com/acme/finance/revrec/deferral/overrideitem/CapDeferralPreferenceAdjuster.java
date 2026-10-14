package com.acme.finance.revrec.deferral.overrideitem;

public record CapDeferralPreferenceAdjuster(double cap) implements DeferralPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralPreference item, double value) {
        return Math.min(value, cap);
    }
}
