package com.acme.finance.revrec.deferral.allocation;

public record CapDeferralClaimAdjuster(double cap) implements DeferralClaimStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralClaim item, double value) {
        return Math.min(value, cap);
    }
}
