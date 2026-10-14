package com.acme.finance.revrec.deferral.tier;

public record PercentDeferralThresholdAdjuster(double percent) implements DeferralThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
