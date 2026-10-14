package com.acme.finance.revrec.deferral.assignment;

public record PercentDeferralDigestAdjuster(double percent) implements DeferralDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
