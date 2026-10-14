package com.acme.finance.revrec.deferral.review;

public record PercentTieredDeferralRollupAdjuster(double percent) implements TieredDeferralRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredDeferralRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
