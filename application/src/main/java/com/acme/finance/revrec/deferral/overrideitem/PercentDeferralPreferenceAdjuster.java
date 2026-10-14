package com.acme.finance.revrec.deferral.overrideitem;

public record PercentDeferralPreferenceAdjuster(double percent) implements DeferralPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
