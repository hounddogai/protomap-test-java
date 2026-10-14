package com.acme.finance.revrec.deferral.review;

public record PercentPrimaryDeferralTierAdjuster(double percent) implements PrimaryDeferralTierStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryDeferralTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
