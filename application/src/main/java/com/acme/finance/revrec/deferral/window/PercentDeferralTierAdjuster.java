package com.acme.finance.revrec.deferral.window;

public record PercentDeferralTierAdjuster(double percent) implements DeferralTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
