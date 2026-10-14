package com.acme.finance.revrec.deferral.review;

public record CapPrimaryDeferralTierAdjuster(double cap) implements PrimaryDeferralTierStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryDeferralTier item, double value) {
        return Math.min(value, cap);
    }
}
