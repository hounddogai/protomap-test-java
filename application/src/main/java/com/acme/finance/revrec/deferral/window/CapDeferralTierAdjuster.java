package com.acme.finance.revrec.deferral.window;

public record CapDeferralTierAdjuster(double cap) implements DeferralTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralTier item, double value) {
        return Math.min(value, cap);
    }
}
