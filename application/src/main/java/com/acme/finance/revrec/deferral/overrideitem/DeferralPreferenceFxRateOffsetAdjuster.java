package com.acme.finance.revrec.deferral.overrideitem;

public record DeferralPreferenceFxRateOffsetAdjuster(double weight) implements DeferralPreferenceStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(DeferralPreference item, double value) {
        return value + item.getFxRate() * weight;
    }
}
