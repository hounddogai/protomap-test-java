package com.acme.finance.revrec.deferral.allocation;

public record PercentDeferralClaimAdjuster(double percent) implements DeferralClaimStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
